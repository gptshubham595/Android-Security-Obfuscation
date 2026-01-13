package q2;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    protected int f4336a;

    /* renamed from: b, reason: collision with root package name */
    protected ByteBuffer f4337b;

    /* renamed from: c, reason: collision with root package name */
    private int f4338c;

    /* renamed from: d, reason: collision with root package name */
    private int f4339d;

    /* renamed from: e, reason: collision with root package name */
    d f4340e = d.a();

    protected int a(int i5) {
        return i5 + this.f4337b.getInt(i5);
    }

    protected int b(int i5) {
        if (i5 < this.f4339d) {
            return this.f4337b.getShort(this.f4338c + i5);
        }
        return 0;
    }

    protected void c(int i5, ByteBuffer byteBuffer) {
        this.f4337b = byteBuffer;
        if (byteBuffer == null) {
            this.f4336a = 0;
            this.f4338c = 0;
            this.f4339d = 0;
        } else {
            this.f4336a = i5;
            int i6 = i5 - byteBuffer.getInt(i5);
            this.f4338c = i6;
            this.f4339d = this.f4337b.getShort(i6);
        }
    }

    protected int d(int i5) {
        int i6 = i5 + this.f4336a;
        return i6 + this.f4337b.getInt(i6) + 4;
    }

    protected int e(int i5) {
        int i6 = i5 + this.f4336a;
        return this.f4337b.getInt(i6 + this.f4337b.getInt(i6));
    }
}
