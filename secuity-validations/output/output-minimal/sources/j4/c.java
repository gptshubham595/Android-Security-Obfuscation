package j4;

import c4.d0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class c extends f {

    /* renamed from: u, reason: collision with root package name */
    public static final c f2996u = new c();

    private c() {
        super(j.f3008c, j.f3009d, j.f3010e, j.f3006a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // c4.d0
    public String toString() {
        return "Dispatchers.Default";
    }

    @Override // c4.d0
    public d0 v(int i5, String str) {
        h4.l.a(i5);
        return i5 >= j.f3008c ? h4.l.b(this, str) : super.v(i5, str);
    }
}
