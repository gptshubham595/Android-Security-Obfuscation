package v;

import java.util.Iterator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d2 implements Iterable, q3.a {

    /* renamed from: d, reason: collision with root package name */
    public final c2 f3179d;

    /* renamed from: e, reason: collision with root package name */
    public final int f3180e;

    /* renamed from: f, reason: collision with root package name */
    public final int f3181f;

    public d2(c2 c2Var, int i4, int i5) {
        this.f3179d = c2Var;
        this.f3180e = i4;
        this.f3181f = i5;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        c2 c2Var = this.f3179d;
        if (c2Var.f3166k != this.f3181f) {
            e2.f();
        }
        int i4 = this.f3180e;
        c2Var.f(i4);
        return new l0(c2Var, i4 + 1, e2.a(c2Var.f3159d, i4) + i4);
    }
}
