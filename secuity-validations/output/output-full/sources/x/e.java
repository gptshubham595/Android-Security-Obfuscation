package x;

import e3.n;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e implements RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    public Object[] f3741d;

    /* renamed from: e, reason: collision with root package name */
    public b f3742e;

    /* renamed from: f, reason: collision with root package name */
    public int f3743f = 0;

    public e(Object[] objArr) {
        this.f3741d = objArr;
    }

    public final void a(int i4, Object obj) {
        int i5 = this.f3743f + 1;
        if (this.f3741d.length < i5) {
            m(i5);
        }
        Object[] objArr = this.f3741d;
        int i6 = this.f3743f;
        if (i4 != i6) {
            System.arraycopy(objArr, i4, objArr, i4 + 1, i6 - i4);
        }
        objArr[i4] = obj;
        this.f3743f++;
    }

    public final void b(Object obj) {
        int i4 = this.f3743f + 1;
        if (this.f3741d.length < i4) {
            m(i4);
        }
        Object[] objArr = this.f3741d;
        int i5 = this.f3743f;
        objArr[i5] = obj;
        this.f3743f = i5 + 1;
    }

    public final void c(int i4, List list) {
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        int i5 = this.f3743f + size;
        if (this.f3741d.length < i5) {
            m(i5);
        }
        Object[] objArr = this.f3741d;
        int i6 = this.f3743f;
        if (i4 != i6) {
            System.arraycopy(objArr, i4, objArr, i4 + size, i6 - i4);
        }
        int size2 = list.size();
        for (int i7 = 0; i7 < size2; i7++) {
            objArr[i4 + i7] = list.get(i7);
        }
        this.f3743f += size;
    }

    public final void d(int i4, e eVar) {
        int i5 = eVar.f3743f;
        if (i5 == 0) {
            return;
        }
        int i6 = this.f3743f + i5;
        if (this.f3741d.length < i6) {
            m(i6);
        }
        Object[] objArr = this.f3741d;
        int i7 = this.f3743f;
        if (i4 != i7) {
            System.arraycopy(objArr, i4, objArr, i4 + i5, i7 - i4);
        }
        System.arraycopy(eVar.f3741d, 0, objArr, i4, i5);
        this.f3743f += i5;
    }

    public final boolean e(int i4, Collection collection) {
        int i5 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size();
        int i6 = this.f3743f + size;
        if (this.f3741d.length < i6) {
            m(i6);
        }
        Object[] objArr = this.f3741d;
        int i7 = this.f3743f;
        if (i4 != i7) {
            System.arraycopy(objArr, i4, objArr, i4 + size, i7 - i4);
        }
        for (Object obj : collection) {
            int i8 = i5 + 1;
            if (i5 < 0) {
                n.U();
                throw null;
            }
            objArr[i5 + i4] = obj;
            i5 = i8;
        }
        this.f3743f += size;
        return true;
    }

    public final List f() {
        b bVar = this.f3742e;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(this);
        this.f3742e = bVar2;
        return bVar2;
    }

    public final void g() {
        Object[] objArr = this.f3741d;
        int i4 = this.f3743f;
        for (int i5 = 0; i5 < i4; i5++) {
            objArr[i5] = null;
        }
        this.f3743f = 0;
    }

    public final boolean h(Object obj) {
        int i4 = this.f3743f - 1;
        if (i4 >= 0) {
            for (int i5 = 0; !p3.g.a(this.f3741d[i5], obj); i5++) {
                if (i5 != i4) {
                }
            }
            return true;
        }
        return false;
    }

    public final int i(Object obj) {
        Object[] objArr = this.f3741d;
        int i4 = this.f3743f;
        for (int i5 = 0; i5 < i4; i5++) {
            if (p3.g.a(obj, objArr[i5])) {
                return i5;
            }
        }
        return -1;
    }

    public final boolean j(Object obj) {
        int i4 = i(obj);
        if (i4 < 0) {
            return false;
        }
        k(i4);
        return true;
    }

    public final Object k(int i4) {
        Object[] objArr = this.f3741d;
        Object obj = objArr[i4];
        int i5 = this.f3743f;
        if (i4 != i5 - 1) {
            int i6 = i4 + 1;
            System.arraycopy(objArr, i6, objArr, i4, i5 - i6);
        }
        int i7 = this.f3743f - 1;
        this.f3743f = i7;
        objArr[i7] = null;
        return obj;
    }

    public final void l(int i4, int i5) {
        if (i5 > i4) {
            int i6 = this.f3743f;
            if (i5 < i6) {
                Object[] objArr = this.f3741d;
                System.arraycopy(objArr, i5, objArr, i4, i6 - i5);
            }
            int i7 = this.f3743f;
            int i8 = i7 - (i5 - i4);
            int i9 = i7 - 1;
            if (i8 <= i9) {
                int i10 = i8;
                while (true) {
                    this.f3741d[i10] = null;
                    if (i10 == i9) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            this.f3743f = i8;
        }
    }

    public final void m(int i4) {
        Object[] objArr = this.f3741d;
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i4, length * 2)];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        this.f3741d = objArr2;
    }
}
