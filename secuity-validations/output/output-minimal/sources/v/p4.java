package v;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class p4 implements Iterator, w3.a {

    /* renamed from: m, reason: collision with root package name */
    private final u3 f5402m;

    /* renamed from: n, reason: collision with root package name */
    private final int f5403n;

    /* renamed from: o, reason: collision with root package name */
    private final d1 f5404o;

    /* renamed from: p, reason: collision with root package name */
    private final q4 f5405p;

    /* renamed from: q, reason: collision with root package name */
    private final int f5406q;

    /* renamed from: r, reason: collision with root package name */
    private int f5407r;

    public p4(u3 u3Var, int i5, d1 d1Var, q4 q4Var) {
        this.f5402m = u3Var;
        this.f5403n = i5;
        this.f5404o = d1Var;
        this.f5405p = q4Var;
        this.f5406q = u3Var.s();
    }

    @Override // java.util.Iterator
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public h0.k next() {
        Object obj;
        ArrayList arrayListE = this.f5404o.e();
        if (arrayListE != null) {
            int i5 = this.f5407r;
            this.f5407r = i5 + 1;
            obj = arrayListE.get(i5);
        } else {
            obj = null;
        }
        if (obj instanceof b) {
            return new v3(this.f5402m, ((b) obj).a(), this.f5406q);
        }
        if (obj instanceof d1) {
            return new r4(this.f5402m, this.f5403n, (d1) obj, new k3(this.f5405p, this.f5407r - 1));
        }
        v.u("Unexpected group information structure");
        throw new i3.f();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        ArrayList arrayListE = this.f5404o.e();
        return arrayListE != null && this.f5407r < arrayListE.size();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
