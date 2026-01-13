package h2;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class q0 {

    /* renamed from: b, reason: collision with root package name */
    public static final q0 f1418b;

    /* renamed from: a, reason: collision with root package name */
    public final m0 f1419a;

    static {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 34) {
            f1418b = l0.f1405s;
        } else if (i4 >= 30) {
            f1418b = j0.f1400r;
        } else {
            f1418b = m0.f1407b;
        }
    }

    public q0(WindowInsets windowInsets) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 34) {
            this.f1419a = new l0(this, windowInsets);
            return;
        }
        if (i4 >= 31) {
            this.f1419a = new k0(this, windowInsets);
            return;
        }
        if (i4 >= 30) {
            this.f1419a = new j0(this, windowInsets);
            return;
        }
        if (i4 >= 29) {
            this.f1419a = new i0(this, windowInsets);
        } else if (i4 >= 28) {
            this.f1419a = new h0(this, windowInsets);
        } else {
            this.f1419a = new g0(this, windowInsets);
        }
    }

    public static q0 b(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        q0 q0Var = new q0(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            int i4 = m.f1406a;
            q0 q0VarA = i.a(view);
            m0 m0Var = q0Var.f1419a;
            m0Var.q(q0VarA);
            m0Var.d(view.getRootView());
            m0Var.s(view.getWindowSystemUiVisibility());
        }
        return q0Var;
    }

    public final WindowInsets a() {
        m0 m0Var = this.f1419a;
        if (m0Var instanceof f0) {
            return ((f0) m0Var).f1387c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q0) {
            return Objects.equals(this.f1419a, ((q0) obj).f1419a);
        }
        return false;
    }

    public final int hashCode() {
        m0 m0Var = this.f1419a;
        if (m0Var == null) {
            return 0;
        }
        return m0Var.hashCode();
    }

    public q0() {
        this.f1419a = new m0(this);
    }
}
