package s3;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c implements Iterator, q3.a {

    /* renamed from: d, reason: collision with root package name */
    public final int f2874d;

    /* renamed from: e, reason: collision with root package name */
    public final int f2875e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f2876f;

    /* renamed from: g, reason: collision with root package name */
    public int f2877g;

    public c(int i4, int i5, int i6) {
        this.f2874d = i6;
        this.f2875e = i5;
        boolean z4 = false;
        if (i6 <= 0 ? i4 >= i5 : i4 <= i5) {
            z4 = true;
        }
        this.f2876f = z4;
        this.f2877g = z4 ? i4 : i5;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2876f;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i4 = this.f2877g;
        if (i4 != this.f2875e) {
            this.f2877g = this.f2874d + i4;
        } else {
            if (!this.f2876f) {
                throw new NoSuchElementException();
            }
            this.f2876f = false;
        }
        return Integer.valueOf(i4);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
