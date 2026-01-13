package d4;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e extends h {

    /* renamed from: g, reason: collision with root package name */
    public static final e f1090g;

    static {
        int i4 = k.f1098c;
        int i5 = k.f1099d;
        long j4 = k.f1100e;
        String str = k.f1096a;
        e eVar = new e();
        eVar.f1092f = new c(i4, i5, j4, str);
        f1090g = eVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // w3.p
    public final String toString() {
        return "Dispatchers.Default";
    }
}
