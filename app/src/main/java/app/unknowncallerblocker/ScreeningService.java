package app.unknowncallerblocker;

import android.telecom.Call;
import android.telecom.CallScreeningService;

/**
 * Rejects every incoming call that Android hands over.
 *
 * Android does not hand over calls from contacts, because this app does not hold
 * READ_CONTACTS (see the manifest). Android binds this service when a call arrives
 * and unbinds it after the response, so nothing runs between calls.
 */
public final class ScreeningService extends CallScreeningService {

    @Override
    public void onScreenCall(Call.Details call) {
        CallResponse.Builder response = new CallResponse.Builder();
        if (call.getCallDirection() == Call.Details.DIRECTION_INCOMING && !Prefs.isPaused(this)) {
            // The call stays in the call log, so a wrongly blocked caller can be found.
            response.setDisallowCall(true).setRejectCall(true).setSkipNotification(true);
        }
        respondToCall(call, response.build());
    }
}
