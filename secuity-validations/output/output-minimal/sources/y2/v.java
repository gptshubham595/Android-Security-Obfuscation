package y2;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class v extends g {

    /* renamed from: c, reason: collision with root package name */
    private final OnBackInvokedDispatcher f6196c;

    /* renamed from: d, reason: collision with root package name */
    private final int f6197d;

    /* renamed from: e, reason: collision with root package name */
    private final OnBackInvokedCallback f6198e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f6199f;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements OnBackAnimationCallback {
        a() {
        }

        public void onBackCancelled() {
            v.this.a();
        }

        public void onBackInvoked() {
            v.this.b();
        }

        public void onBackProgressed(BackEvent backEvent) {
            v3.n.e(backEvent, "backEvent");
            v.this.c(o.a(backEvent));
        }

        public void onBackStarted(BackEvent backEvent) {
            v3.n.e(backEvent, "backEvent");
            v.this.d(o.a(backEvent));
        }
    }

    public /* synthetic */ v(OnBackInvokedDispatcher onBackInvokedDispatcher, int i5, v3.h hVar) {
        this(onBackInvokedDispatcher, i5);
    }

    private final OnBackInvokedCallback n() {
        return t.a(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(v vVar) {
        vVar.b();
    }

    private final void p(boolean z4) {
        if (z4 && !this.f6199f) {
            this.f6196c.registerOnBackInvokedCallback(this.f6197d, this.f6198e);
            this.f6199f = true;
        } else {
            if (z4 || !this.f6199f) {
                return;
            }
            this.f6196c.unregisterOnBackInvokedCallback(this.f6198e);
            this.f6199f = false;
        }
    }

    @Override // y2.g
    protected void j(boolean z4) {
        p(z4);
    }

    private v(OnBackInvokedDispatcher onBackInvokedDispatcher, int i5) {
        this.f6196c = onBackInvokedDispatcher;
        this.f6197d = i5;
        this.f6198e = Build.VERSION.SDK_INT == 33 ? new OnBackInvokedCallback() { // from class: y2.u
            public final void onBackInvoked() {
                v.o(this.f6195a);
            }
        } : n();
    }
}
