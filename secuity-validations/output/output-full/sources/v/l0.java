package v;

import java.util.Iterator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class l0 implements Iterator, q3.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3251d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final c2 f3252e;

    /* renamed from: f, reason: collision with root package name */
    public final int f3253f;

    /* renamed from: g, reason: collision with root package name */
    public int f3254g;

    /* renamed from: h, reason: collision with root package name */
    public int f3255h;

    public l0(c2 c2Var, int i4, int i5) {
        this.f3252e = c2Var;
        this.f3253f = i5;
        this.f3254g = i4;
        this.f3255h = c2Var.f3166k;
        if (c2Var.f3165j) {
            e2.f();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f3251d) {
            case 0:
                return this.f3254g < this.f3253f;
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f3251d) {
            case 0:
                c2 c2Var = this.f3252e;
                int i4 = c2Var.f3166k;
                int i5 = this.f3255h;
                if (i4 != i5) {
                    e2.f();
                }
                int i6 = this.f3254g;
                this.f3254g = e2.a(c2Var.f3159d, i6) + i6;
                return new d2(c2Var, i6, i5);
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f3251d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public l0(c2 c2Var, int i4, m0 m0Var, y yVar) {
        this.f3252e = c2Var;
        this.f3253f = i4;
        this.f3254g = c2Var.f3166k;
    }
}
