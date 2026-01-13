package g4;

import f4.f0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class x extends f4.w implements f0 {
    public x(int i5) {
        super(1, Integer.MAX_VALUE, e4.a.f1941n);
        k(Integer.valueOf(i5));
    }

    @Override // f4.f0
    /* renamed from: a0, reason: merged with bridge method [inline-methods] */
    public Integer getValue() {
        Integer numValueOf;
        synchronized (this) {
            numValueOf = Integer.valueOf(((Number) N()).intValue());
        }
        return numValueOf;
    }

    public final boolean b0(int i5) {
        boolean zK;
        synchronized (this) {
            zK = k(Integer.valueOf(((Number) N()).intValue() + i5));
        }
        return zK;
    }
}
