package r;

import v.t4;
import v3.h;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class c implements l.e {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f4347a;

    /* renamed from: b, reason: collision with root package name */
    private final float f4348b;

    /* renamed from: c, reason: collision with root package name */
    private final t4 f4349c;

    public /* synthetic */ c(boolean z4, float f5, t4 t4Var, h hVar) {
        this(z4, f5, t4Var);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f4347a == cVar.f4347a && y1.h.g(this.f4348b, cVar.f4348b) && n.a(this.f4349c, cVar.f4349c);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.f4347a) * 31) + y1.h.h(this.f4348b)) * 31) + this.f4349c.hashCode();
    }

    private c(boolean z4, float f5, t4 t4Var) {
        this.f4347a = z4;
        this.f4348b = f5;
        this.f4349c = t4Var;
    }
}
