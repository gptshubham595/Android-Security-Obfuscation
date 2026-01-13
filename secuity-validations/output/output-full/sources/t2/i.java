package t2;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class i extends d {

    /* renamed from: c, reason: collision with root package name */
    public final OnBackInvokedDispatcher f2902c;

    /* renamed from: d, reason: collision with root package name */
    public final OnBackInvokedCallback f2903d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f2904e;

    public i(OnBackInvokedDispatcher onBackInvokedDispatcher, int i4) {
        this.f2902c = onBackInvokedDispatcher;
        this.f2903d = Build.VERSION.SDK_INT == 33 ? new OnBackInvokedCallback() { // from class: t2.j
            public final void onBackInvoked() {
                this.f2905a.a();
            }
        } : new k(this);
    }

    @Override // t2.d
    public final void b() {
        if (this.f2904e) {
            this.f2902c.unregisterOnBackInvokedCallback(this.f2903d);
            this.f2904e = false;
        }
    }
}
