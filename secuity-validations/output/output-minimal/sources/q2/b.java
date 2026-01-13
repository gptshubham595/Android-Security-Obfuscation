package q2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b extends c {
    public static b h(ByteBuffer byteBuffer) {
        return i(byteBuffer, new b());
    }

    public static b i(ByteBuffer byteBuffer, b bVar) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return bVar.f(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public b f(int i5, ByteBuffer byteBuffer) {
        g(i5, byteBuffer);
        return this;
    }

    public void g(int i5, ByteBuffer byteBuffer) {
        c(i5, byteBuffer);
    }

    public a j(a aVar, int i5) {
        int iB = b(6);
        if (iB != 0) {
            return aVar.f(a(d(iB) + (i5 * 4)), this.f4337b);
        }
        return null;
    }

    public int k() {
        int iB = b(6);
        if (iB != 0) {
            return e(iB);
        }
        return 0;
    }

    public int l() {
        int iB = b(4);
        if (iB != 0) {
            return this.f4337b.getInt(iB + this.f4336a);
        }
        return 0;
    }
}
