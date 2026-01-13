package l0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class h {
    public static final long a(b bVar) {
        float x4 = bVar.a().getX();
        float y4 = bVar.a().getY();
        return o0.f.e((Float.floatToRawIntBits(x4) << 32) | (Float.floatToRawIntBits(y4) & 4294967295L));
    }
}
