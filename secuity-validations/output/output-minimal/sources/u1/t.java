package u1;

import android.graphics.Typeface;
import v.t4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class t {

    /* renamed from: a, reason: collision with root package name */
    private final t4 f5130a;

    /* renamed from: b, reason: collision with root package name */
    private final t f5131b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f5132c;

    public t(t4 t4Var, t tVar) {
        this.f5130a = t4Var;
        this.f5131b = tVar;
        this.f5132c = t4Var.getValue();
    }

    public final Typeface a() {
        Object obj = this.f5132c;
        v3.n.c(obj, "null cannot be cast to non-null type android.graphics.Typeface");
        return (Typeface) obj;
    }

    public final boolean b() {
        if (this.f5130a.getValue() != this.f5132c) {
            return true;
        }
        t tVar = this.f5131b;
        return tVar != null && tVar.b();
    }
}
