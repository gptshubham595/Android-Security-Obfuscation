package v3;

import d3.h;
import java.util.Iterator;
import java.util.NoSuchElementException;
import u3.i;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a implements Iterator, q3.a {

    /* renamed from: d, reason: collision with root package name */
    public int f3561d = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f3562e;

    /* renamed from: f, reason: collision with root package name */
    public int f3563f;

    /* renamed from: g, reason: collision with root package name */
    public s3.d f3564g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i f3565h;

    public a(i iVar) {
        this.f3565h = iVar;
        int iJ = o.d.j(0, 0, ((CharSequence) iVar.f3130b).length());
        this.f3562e = iJ;
        this.f3563f = iJ;
    }

    public final void a() {
        h hVar;
        i iVar = this.f3565h;
        CharSequence charSequence = (CharSequence) iVar.f3130b;
        int i4 = this.f3563f;
        if (i4 < 0) {
            this.f3561d = 0;
            this.f3564g = null;
            return;
        }
        if (i4 <= charSequence.length() && (hVar = (h) ((c1.a) iVar.f3131c).g(charSequence, Integer.valueOf(this.f3563f))) != null) {
            int iIntValue = ((Number) hVar.f1052d).intValue();
            int iIntValue2 = ((Number) hVar.f1053e).intValue();
            this.f3564g = o.d.A(this.f3562e, iIntValue);
            int i5 = iIntValue + iIntValue2;
            this.f3562e = i5;
            this.f3563f = i5 + (iIntValue2 == 0 ? 1 : 0);
        } else {
            this.f3564g = new s3.d(this.f3562e, g.A(charSequence), 1);
            this.f3563f = -1;
        }
        this.f3561d = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f3561d == -1) {
            a();
        }
        return this.f3561d == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f3561d == -1) {
            a();
        }
        if (this.f3561d == 0) {
            throw new NoSuchElementException();
        }
        s3.d dVar = this.f3564g;
        p3.g.c(dVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.f3564g = null;
        this.f3561d = -1;
        return dVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
