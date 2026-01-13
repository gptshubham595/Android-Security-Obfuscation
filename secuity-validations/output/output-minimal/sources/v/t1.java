package v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface t1 extends t4, v1 {
    int d();

    void k(int i5);

    default void l(int i5) {
        k(i5);
    }

    @Override // v.v1
    /* bridge */ /* synthetic */ default void setValue(Object obj) {
        l(((Number) obj).intValue());
    }

    @Override // v.t4
    default Integer getValue() {
        return Integer.valueOf(d());
    }
}
