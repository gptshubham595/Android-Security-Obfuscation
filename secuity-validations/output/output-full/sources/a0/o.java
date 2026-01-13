package a0;

import java.util.Iterator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class o implements Iterator, q3.a {

    /* renamed from: d, reason: collision with root package name */
    public Object[] f30d = n.f25e.f29d;

    /* renamed from: e, reason: collision with root package name */
    public int f31e;

    /* renamed from: f, reason: collision with root package name */
    public int f32f;

    public final void a(Object[] objArr, int i4, int i5) {
        this.f30d = objArr;
        this.f31e = i4;
        this.f32f = i5;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f32f < this.f31e;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
