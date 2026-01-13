package h2;

import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public class r0 extends a.a {

    /* renamed from: a, reason: collision with root package name */
    public final Window f1422a;

    public r0(Window window) {
        this.f1422a = window;
    }

    @Override // a.a
    public final void G(boolean z4) {
        Window window = this.f1422a;
        if (!z4) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
        } else {
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 8192);
        }
    }
}
