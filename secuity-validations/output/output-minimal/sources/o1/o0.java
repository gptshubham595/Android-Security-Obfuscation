package o1;

import android.os.Build;
import android.text.StaticLayout;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class o0 implements d1 {
    @Override // o1.d1
    public StaticLayout a(e1 e1Var) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(e1Var.r(), e1Var.q(), e1Var.e(), e1Var.o(), e1Var.u());
        builderObtain.setTextDirection(e1Var.s());
        builderObtain.setAlignment(e1Var.a());
        builderObtain.setMaxLines(e1Var.n());
        builderObtain.setEllipsize(e1Var.c());
        builderObtain.setEllipsizedWidth(e1Var.d());
        builderObtain.setLineSpacing(e1Var.l(), e1Var.m());
        builderObtain.setIncludePad(e1Var.g());
        builderObtain.setBreakStrategy(e1Var.b());
        builderObtain.setHyphenationFrequency(e1Var.f());
        builderObtain.setIndents(e1Var.i(), e1Var.p());
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 26) {
            q0.a(builderObtain, e1Var.h());
        }
        if (i5 >= 28) {
            s0.a(builderObtain, e1Var.t());
        }
        if (i5 >= 33) {
            z0.b(builderObtain, e1Var.j(), e1Var.k());
        }
        if (i5 >= 35) {
            b1.a(builderObtain);
        }
        return builderObtain.build();
    }

    @Override // o1.d1
    public boolean b(StaticLayout staticLayout, boolean z4) {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 33) {
            return z0.a(staticLayout);
        }
        if (i5 >= 28) {
            return z4;
        }
        return false;
    }
}
