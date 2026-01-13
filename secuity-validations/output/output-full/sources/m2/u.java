package m2;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f2232d = new ThreadLocal();

    /* renamed from: a, reason: collision with root package name */
    public final int f2233a;

    /* renamed from: b, reason: collision with root package name */
    public final i0.a f2234b;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f2235c = 0;

    public u(i0.a aVar, int i4) {
        this.f2234b = aVar;
        this.f2233a = i4;
    }

    public final int a(int i4) {
        n2.a aVarB = b();
        int iA = aVarB.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) aVarB.f1282g;
        int i5 = iA + aVarB.f1279d;
        return byteBuffer.getInt((i4 * 4) + byteBuffer.getInt(i5) + i5 + 4);
    }

    public final n2.a b() {
        ThreadLocal threadLocal = f2232d;
        n2.a aVar = (n2.a) threadLocal.get();
        if (aVar == null) {
            aVar = new n2.a();
            threadLocal.set(aVar);
        }
        n2.b bVar = (n2.b) this.f2234b.f1608a;
        int iA = bVar.a(6);
        if (iA != 0) {
            int i4 = iA + bVar.f1279d;
            int i5 = (this.f2233a * 4) + ((ByteBuffer) bVar.f1282g).getInt(i4) + i4 + 4;
            int i6 = ((ByteBuffer) bVar.f1282g).getInt(i5) + i5;
            ByteBuffer byteBuffer = (ByteBuffer) bVar.f1282g;
            aVar.f1282g = byteBuffer;
            if (byteBuffer != null) {
                aVar.f1279d = i6;
                int i7 = i6 - byteBuffer.getInt(i6);
                aVar.f1280e = i7;
                aVar.f1281f = ((ByteBuffer) aVar.f1282g).getShort(i7);
                return aVar;
            }
            aVar.f1279d = 0;
            aVar.f1280e = 0;
            aVar.f1281f = 0;
        }
        return aVar;
    }

    public final String toString() {
        int i4;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        n2.a aVarB = b();
        int iA = aVarB.a(4);
        sb.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) aVarB.f1282g).getInt(iA + aVarB.f1279d) : 0));
        sb.append(", codepoints:");
        n2.a aVarB2 = b();
        int iA2 = aVarB2.a(16);
        if (iA2 != 0) {
            int i5 = iA2 + aVarB2.f1279d;
            i4 = ((ByteBuffer) aVarB2.f1282g).getInt(((ByteBuffer) aVarB2.f1282g).getInt(i5) + i5);
        } else {
            i4 = 0;
        }
        for (int i6 = 0; i6 < i4; i6++) {
            sb.append(Integer.toHexString(a(i6)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
