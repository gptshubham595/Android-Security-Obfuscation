package z;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class g extends a {

    /* renamed from: f, reason: collision with root package name */
    public final e f3839f;

    /* renamed from: g, reason: collision with root package name */
    public int f3840g;

    /* renamed from: h, reason: collision with root package name */
    public i f3841h;

    /* renamed from: i, reason: collision with root package name */
    public int f3842i;

    public g(e eVar, int i4) {
        super(i4, eVar.f3836k);
        this.f3839f = eVar;
        this.f3840g = eVar.e();
        this.f3842i = -1;
        b();
    }

    public final void a() {
        if (this.f3840g != this.f3839f.e()) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // z.a, java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i4 = this.f3821d;
        e eVar = this.f3839f;
        eVar.add(i4, obj);
        this.f3821d++;
        this.f3822e = eVar.a();
        this.f3840g = eVar.e();
        this.f3842i = -1;
        b();
    }

    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void b() {
        e eVar = this.f3839f;
        Object[] objArr = eVar.f3834i;
        if (objArr == null) {
            this.f3841h = null;
            return;
        }
        int i4 = (eVar.f3836k - 1) & (-32);
        int i5 = this.f3821d;
        if (i5 > i4) {
            i5 = i4;
        }
        int i6 = (eVar.f3832g / 5) + 1;
        i iVar = this.f3841h;
        if (iVar == null) {
            this.f3841h = new i(objArr, i5, i4, i6);
            return;
        }
        iVar.f3821d = i5;
        iVar.f3822e = i4;
        iVar.f3845f = i6;
        if (iVar.f3846g.length < i6) {
            iVar.f3846g = new Object[i6];
        }
        iVar.f3846g[0] = objArr;
        ?? r6 = i5 == i4 ? 1 : 0;
        iVar.f3847h = r6;
        iVar.b(i5 - r6, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f3821d;
        this.f3842i = i4;
        i iVar = this.f3841h;
        e eVar = this.f3839f;
        if (iVar == null) {
            Object[] objArr = eVar.f3835j;
            this.f3821d = i4 + 1;
            return objArr[i4];
        }
        if (iVar.hasNext()) {
            this.f3821d++;
            return iVar.next();
        }
        Object[] objArr2 = eVar.f3835j;
        int i5 = this.f3821d;
        this.f3821d = i5 + 1;
        return objArr2[i5 - iVar.f3822e];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f3821d;
        this.f3842i = i4 - 1;
        i iVar = this.f3841h;
        e eVar = this.f3839f;
        if (iVar == null) {
            Object[] objArr = eVar.f3835j;
            int i5 = i4 - 1;
            this.f3821d = i5;
            return objArr[i5];
        }
        int i6 = iVar.f3822e;
        if (i4 <= i6) {
            this.f3821d = i4 - 1;
            return iVar.previous();
        }
        Object[] objArr2 = eVar.f3835j;
        int i7 = i4 - 1;
        this.f3821d = i7;
        return objArr2[i7 - i6];
    }

    @Override // z.a, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i4 = this.f3842i;
        if (i4 == -1) {
            throw new IllegalStateException();
        }
        e eVar = this.f3839f;
        eVar.b(i4);
        int i5 = this.f3842i;
        if (i5 < this.f3821d) {
            this.f3821d = i5;
        }
        this.f3822e = eVar.a();
        this.f3840g = eVar.e();
        this.f3842i = -1;
        b();
    }

    @Override // z.a, java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i4 = this.f3842i;
        if (i4 == -1) {
            throw new IllegalStateException();
        }
        e eVar = this.f3839f;
        eVar.set(i4, obj);
        this.f3840g = eVar.e();
        b();
    }
}
