package q1;

import android.graphics.Typeface;
import q1.h0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    private final y f4332a = c0.a();

    public h0 a(e0 e0Var, w wVar, u3.l lVar, u3.l lVar2) {
        Typeface typefaceB;
        h hVarC = e0Var.c();
        if (hVarC == null || (hVarC instanceof f)) {
            typefaceB = this.f4332a.b(e0Var.e(), e0Var.d());
        } else {
            if (!(hVarC instanceof u)) {
                return null;
            }
            typefaceB = this.f4332a.a((u) e0Var.c(), e0Var.e(), e0Var.d());
        }
        return new h0.a(typefaceB, false, 2, null);
    }
}
