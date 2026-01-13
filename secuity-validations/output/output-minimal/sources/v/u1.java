package v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface u1 extends t4, v1 {
    long b();

    void h(long j5);

    default void j(long j5) {
        h(j5);
    }

    @Override // v.v1
    /* bridge */ /* synthetic */ default void setValue(Object obj) {
        j(((Number) obj).longValue());
    }

    @Override // v.t4
    default Long getValue() {
        return Long.valueOf(b());
    }
}
