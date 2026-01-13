package androidx.emoji2.text;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
abstract class m {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class a implements c {

        /* renamed from: a, reason: collision with root package name */
        private final ByteBuffer f1062a;

        a(ByteBuffer byteBuffer) {
            this.f1062a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // androidx.emoji2.text.m.c
        public void a(int i5) {
            ByteBuffer byteBuffer = this.f1062a;
            byteBuffer.position(byteBuffer.position() + i5);
        }

        @Override // androidx.emoji2.text.m.c
        public long b() {
            return m.c(this.f1062a.getInt());
        }

        @Override // androidx.emoji2.text.m.c
        public int c() {
            return this.f1062a.getInt();
        }

        @Override // androidx.emoji2.text.m.c
        public long getPosition() {
            return this.f1062a.position();
        }

        @Override // androidx.emoji2.text.m.c
        public int readUnsignedShort() {
            return m.d(this.f1062a.getShort());
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class b {

        /* renamed from: a, reason: collision with root package name */
        private final long f1063a;

        /* renamed from: b, reason: collision with root package name */
        private final long f1064b;

        b(long j5, long j6) {
            this.f1063a = j5;
            this.f1064b = j6;
        }

        long a() {
            return this.f1063a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private interface c {
        void a(int i5);

        long b();

        int c();

        long getPosition();

        int readUnsignedShort();
    }

    private static b a(c cVar) throws IOException {
        long jB;
        cVar.a(4);
        int unsignedShort = cVar.readUnsignedShort();
        if (unsignedShort > 100) {
            throw new IOException("Cannot read metadata.");
        }
        cVar.a(6);
        int i5 = 0;
        while (true) {
            if (i5 >= unsignedShort) {
                jB = -1;
                break;
            }
            int iC = cVar.c();
            cVar.a(4);
            jB = cVar.b();
            cVar.a(4);
            if (1835365473 == iC) {
                break;
            }
            i5++;
        }
        if (jB != -1) {
            cVar.a((int) (jB - cVar.getPosition()));
            cVar.a(12);
            long jB2 = cVar.b();
            for (int i6 = 0; i6 < jB2; i6++) {
                int iC2 = cVar.c();
                long jB3 = cVar.b();
                long jB4 = cVar.b();
                if (1164798569 == iC2 || 1701669481 == iC2) {
                    return new b(jB3 + jB, jB4);
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    static q2.b b(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position((int) a(new a(byteBufferDuplicate)).a());
        return q2.b.h(byteBufferDuplicate);
    }

    static long c(int i5) {
        return i5 & 4294967295L;
    }

    static int d(short s4) {
        return s4 & 65535;
    }
}
