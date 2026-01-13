package y3;

import j3.f0;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class e extends f0 {

    /* renamed from: m, reason: collision with root package name */
    private final int f6208m;

    /* renamed from: n, reason: collision with root package name */
    private final int f6209n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f6210o;

    /* renamed from: p, reason: collision with root package name */
    private int f6211p;

    public e(int i5, int i6, int i7) {
        this.f6208m = i7;
        this.f6209n = i6;
        boolean z4 = false;
        if (i7 <= 0 ? i5 >= i6 : i5 <= i6) {
            z4 = true;
        }
        this.f6210o = z4;
        this.f6211p = z4 ? i5 : i6;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f6210o;
    }

    @Override // j3.f0
    public int nextInt() {
        int i5 = this.f6211p;
        if (i5 != this.f6209n) {
            this.f6211p = this.f6208m + i5;
            return i5;
        }
        if (!this.f6210o) {
            throw new NoSuchElementException();
        }
        this.f6210o = false;
        return i5;
    }
}
