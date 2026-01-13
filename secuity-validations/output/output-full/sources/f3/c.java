package f3;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c extends e implements Iterator, q3.a {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f1276h;

    public c(f fVar, int i4) {
        this.f1276h = i4;
        p3.g.e(fVar, "map");
        this.f1282g = fVar;
        this.f1280e = -1;
        this.f1281f = fVar.f1291k;
        c();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f1276h) {
            case 0:
                b();
                int i4 = this.f1279d;
                f fVar = (f) this.f1282g;
                if (i4 >= fVar.f1289i) {
                    throw new NoSuchElementException();
                }
                this.f1279d = i4 + 1;
                this.f1280e = i4;
                d dVar = new d(fVar, i4);
                c();
                return dVar;
            case 1:
                b();
                int i5 = this.f1279d;
                f fVar2 = (f) this.f1282g;
                if (i5 >= fVar2.f1289i) {
                    throw new NoSuchElementException();
                }
                this.f1279d = i5 + 1;
                this.f1280e = i5;
                Object obj = fVar2.f1284d[i5];
                c();
                return obj;
            default:
                b();
                int i6 = this.f1279d;
                f fVar3 = (f) this.f1282g;
                if (i6 >= fVar3.f1289i) {
                    throw new NoSuchElementException();
                }
                this.f1279d = i6 + 1;
                this.f1280e = i6;
                Object[] objArr = fVar3.f1285e;
                p3.g.b(objArr);
                Object obj2 = objArr[this.f1280e];
                c();
                return obj2;
        }
    }
}
