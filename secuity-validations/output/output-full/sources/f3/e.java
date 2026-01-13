package f3;

import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: d, reason: collision with root package name */
    public int f1279d;

    /* renamed from: e, reason: collision with root package name */
    public int f1280e;

    /* renamed from: f, reason: collision with root package name */
    public int f1281f;

    /* renamed from: g, reason: collision with root package name */
    public Object f1282g;

    public e() {
        if (a2.b.f40f == null) {
            a2.b.f40f = new a2.b(18);
        }
    }

    public int a(int i4) {
        if (i4 < this.f1281f) {
            return ((ByteBuffer) this.f1282g).getShort(this.f1280e + i4);
        }
        return 0;
    }

    public void b() {
        if (((f) this.f1282g).f1291k != this.f1281f) {
            throw new ConcurrentModificationException();
        }
    }

    public void c() {
        while (true) {
            int i4 = this.f1279d;
            f fVar = (f) this.f1282g;
            if (i4 >= fVar.f1289i || fVar.f1286f[i4] >= 0) {
                return;
            } else {
                this.f1279d = i4 + 1;
            }
        }
    }

    public boolean hasNext() {
        return this.f1279d < ((f) this.f1282g).f1289i;
    }

    public void remove() {
        f fVar = (f) this.f1282g;
        b();
        if (this.f1280e == -1) {
            throw new IllegalStateException("Call next() before removing element from the iterator.");
        }
        fVar.b();
        fVar.k(this.f1280e);
        this.f1280e = -1;
        this.f1281f = fVar.f1291k;
    }
}
