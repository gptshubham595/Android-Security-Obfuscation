package h2;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public class u0 extends a.a {

    /* renamed from: a, reason: collision with root package name */
    public final WindowInsetsController f1433a;

    /* renamed from: b, reason: collision with root package name */
    public final Window f1434b;

    public u0(Window window) {
        this.f1433a = window.getInsetsController();
        this.f1434b = window;
    }

    @Override // a.a
    public final void F(boolean z4) {
        Window window = this.f1434b;
        if (z4) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            this.f1433a.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
        }
        this.f1433a.setSystemBarsAppearance(0, 16);
    }

    @Override // a.a
    public final void G(boolean z4) {
        Window window = this.f1434b;
        if (z4) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            this.f1433a.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
        }
        this.f1433a.setSystemBarsAppearance(0, 8);
    }
}
