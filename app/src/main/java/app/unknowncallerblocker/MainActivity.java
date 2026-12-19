package app.unknowncallerblocker;

import android.app.Activity;
import android.app.role.RoleManager;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

/** One screen: shows whether blocking is on, and one button to change that. */
public final class MainActivity extends Activity {
    private static final int REQUEST_ROLE = 1;

    private RoleManager roles;
    private TextView status;
    private TextView detail;
    private Button button;
    /** Android stops showing the role prompt after repeated refusals, so offer Settings. */
    private boolean promptRefused;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        roles = getSystemService(RoleManager.class);

        int pad = Math.round(24 * getResources().getDisplayMetrics().density);
        status = new TextView(this);
        status.setTextAppearance(android.R.style.TextAppearance_DeviceDefault_Large);
        status.setGravity(Gravity.CENTER);
        detail = new TextView(this);
        detail.setGravity(Gravity.CENTER);
        detail.setPadding(0, pad / 2, 0, pad);
        button = new Button(this);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(pad, pad, pad, pad);
        root.addView(status);
        root.addView(detail);
        root.addView(button, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        setContentView(root);
    }

    @Override
    protected void onResume() {
        super.onResume();
        refresh();
    }

    @Override
    protected void onActivityResult(int request, int result, Intent data) {
        promptRefused = request == REQUEST_ROLE && result != RESULT_OK;
        refresh();
    }

    private void refresh() {
        if (!roles.isRoleAvailable(RoleManager.ROLE_CALL_SCREENING)) {
            show(R.string.unsupported, R.string.unsupported_detail, 0, null);
        } else if (!roles.isRoleHeld(RoleManager.ROLE_CALL_SCREENING)) {
            if (promptRefused) {
                show(R.string.off, R.string.refused_detail, R.string.open_settings, () ->
                        startActivity(new Intent(Settings.ACTION_MANAGE_DEFAULT_APPS_SETTINGS)));
            } else {
                show(R.string.off, R.string.off_detail, R.string.turn_on, () ->
                        startActivityForResult(roles.createRequestRoleIntent(
                                RoleManager.ROLE_CALL_SCREENING), REQUEST_ROLE));
            }
        } else if (Prefs.isPaused(this)) {
            show(R.string.paused, R.string.paused_detail, R.string.resume, () -> setPaused(false));
        } else {
            show(R.string.on, R.string.on_detail, R.string.pause, () -> setPaused(true));
        }
    }

    private void setPaused(boolean paused) {
        Prefs.setPaused(this, paused);
        refresh();
    }

    private void show(int title, int text, int action, Runnable onClick) {
        status.setText(title);
        detail.setText(text);
        button.setVisibility(onClick == null ? Button.GONE : Button.VISIBLE);
        if (onClick != null) {
            button.setText(action);
            button.setOnClickListener(v -> onClick.run());
        }
    }
}
