"""Renders the Google Play icon and banners. Run: python3 store/graphics/render.py"""
import pathlib
from playwright.sync_api import sync_playwright
HERE = pathlib.Path(__file__).parent
SHIELD = "M54,23L79,32V54C79,70 68,80 54,86C40,80 29,70 29,54V32ZM54,37a8.5,8.5 0,1 0,0 17a8.5,8.5 0,1 0,0 -17zM38,71c0,-9 7,-13.5 16,-13.5s16,4.5 16,13.5z"
GREEN = "#1B5E4B"
def shield(view, size, fill="#fff"):
    return f'<svg width="{size}" height="{size}" viewBox="{view}"><path fill="{fill}" fill-rule="evenodd" d="{SHIELD}"/></svg>'
def banner(line, sub):
    return f'''<body style="margin:0;width:1024px;height:500px;background:{GREEN};color:#fff;font-family:Roboto,'Noto Sans','DejaVu Sans',sans-serif;display:flex;align-items:center">
<div style="margin-left:84px;width:560px"><div style="font-size:64px;line-height:1.12;font-weight:700;letter-spacing:-1px">{line}</div>
<div style="font-size:27px;line-height:1.4;margin-top:24px;color:#CFE5DC">{sub}</div></div>
<div style="margin-left:36px">{shield("26 20 56 69", 300)}</div></body>'''
PAGES = {
    "icon-512.png": (512, 512, f'<body style="margin:0;background:{GREEN}">{shield("18 18 72 72", 512)}</body>'),
    "banner-en.png": (1024, 500, banner("Only your contacts can ring", "Unknown callers are blocked. Your phone app stays the same.")),
    "banner-es.png": (1024, 500, banner("Solo tus contactos pueden llamarte", "Los desconocidos quedan bloqueados. Tu app de teléfono no cambia.")),
}
with sync_playwright() as p:
    browser = p.chromium.launch(executable_path="/usr/bin/chromium")
    for name, (w, h, html) in PAGES.items():
        page = browser.new_page(viewport={"width": w, "height": h})
        page.set_content(html); page.screenshot(path=HERE / name); page.close()
    browser.close()
