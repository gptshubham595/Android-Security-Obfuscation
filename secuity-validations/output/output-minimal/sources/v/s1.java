package v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface s1 extends t4, v1 {
    void f(float f5);

    float g();

    default void m(float f5) {
        f(f5);
    }

    @Override // v.v1
    /* bridge */ /* synthetic */ default void setValue(Object obj) {
        m(((Number) obj).floatValue());
    }

    @Override // v.t4
    default Float getValue() {
        return Float.valueOf(g());
    }
}
