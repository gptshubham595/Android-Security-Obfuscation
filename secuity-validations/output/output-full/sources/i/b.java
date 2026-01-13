package i;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b implements Iterator, q3.a {

    /* renamed from: d, reason: collision with root package name */
    public int f1465d;

    /* renamed from: e, reason: collision with root package name */
    public int f1466e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1467f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f1468g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f1469h;

    public b(int i4) {
        this.f1465d = i4;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1466e < this.f1465d;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objE;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f1466e;
        switch (this.f1468g) {
            case 0:
                objE = ((f) this.f1469h).e(i4);
                break;
            case 1:
                objE = ((f) this.f1469h).h(i4);
                break;
            default:
                objE = ((g) this.f1469h).f1506e[i4];
                break;
        }
        this.f1466e++;
        this.f1467f = true;
        return objE;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f1467f) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i4 = this.f1466e - 1;
        this.f1466e = i4;
        switch (this.f1468g) {
            case 0:
                ((f) this.f1469h).f(i4);
                break;
            case 1:
                ((f) this.f1469h).f(i4);
                break;
            default:
                ((g) this.f1469h).a(i4);
                break;
        }
        this.f1465d--;
        this.f1467f = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(g gVar) {
        this(gVar.f1507f);
        this.f1468g = 2;
        this.f1469h = gVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(f fVar, int i4) {
        this(fVar.f1558f);
        this.f1468g = i4;
        switch (i4) {
            case 1:
                this.f1469h = fVar;
                this(fVar.f1558f);
                break;
            default:
                this.f1469h = fVar;
                break;
        }
    }
}
