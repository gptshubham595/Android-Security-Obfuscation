package d1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class v {
    /* JADX INFO: Access modifiers changed from: private */
    public static final long a(float f5, boolean z4, boolean z5) {
        return q.b((((z4 ? 1L : 0L) | (z5 ? 2L : 0L)) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32));
    }

    static /* synthetic */ long b(float f5, boolean z4, boolean z5, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            z5 = false;
        }
        return a(f5, z4, z5);
    }
}
