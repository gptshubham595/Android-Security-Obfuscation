package z;

import e3.l;
import f0.r;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class h extends b {

    /* renamed from: e, reason: collision with root package name */
    public static final h f3843e = new h(new Object[0]);

    /* renamed from: d, reason: collision with root package name */
    public final Object[] f3844d;

    public h(Object[] objArr) {
        this.f3844d = objArr;
    }

    @Override // e3.a
    public final int a() {
        return this.f3844d.length;
    }

    @Override // z.b
    public final b b(int i4, Object obj) {
        Object[] objArr = this.f3844d;
        a.a.k(i4, objArr.length);
        if (i4 == objArr.length) {
            return c(obj);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            l.R(objArr, objArr2, 0, i4, 6);
            l.P(objArr, objArr2, i4 + 1, i4, objArr.length);
            objArr2[i4] = obj;
            return new h(objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        p3.g.d(objArrCopyOf, "copyOf(...)");
        l.P(objArr, objArrCopyOf, i4 + 1, i4, objArr.length - 1);
        objArrCopyOf[i4] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new d(objArrCopyOf, objArr3, objArr.length + 1, 0);
    }

    @Override // z.b
    public final b c(Object obj) {
        Object[] objArr = this.f3844d;
        if (objArr.length >= 32) {
            Object[] objArr2 = new Object[32];
            objArr2[0] = obj;
            return new d(objArr, objArr2, objArr.length + 1, 0);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
        p3.g.d(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[objArr.length] = obj;
        return new h(objArrCopyOf);
    }

    @Override // z.b
    public final b d(Collection collection) {
        Object[] objArr = this.f3844d;
        if (collection.size() + objArr.length > 32) {
            e eVarE = e();
            eVarE.addAll(collection);
            return eVarE.c();
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        p3.g.d(objArrCopyOf, "copyOf(...)");
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[length] = it.next();
            length++;
        }
        return new h(objArrCopyOf);
    }

    @Override // z.b
    public final e e() {
        return new e(this, null, this.f3844d, 0);
    }

    @Override // z.b
    public final b f(r rVar) {
        Object[] objArr = this.f3844d;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArrCopyOf = objArr;
        boolean z4 = false;
        for (int i4 = 0; i4 < length2; i4++) {
            Object obj = objArr[i4];
            if (((Boolean) rVar.h(obj)).booleanValue()) {
                if (!z4) {
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    p3.g.d(objArrCopyOf, "copyOf(...)");
                    z4 = true;
                    length = i4;
                }
            } else if (z4) {
                objArrCopyOf[length] = obj;
                length++;
            }
        }
        return length == objArr.length ? this : length == 0 ? f3843e : new h(l.S(objArrCopyOf, 0, length));
    }

    @Override // z.b
    public final b g(int i4) {
        Object[] objArr = this.f3844d;
        a.a.i(i4, objArr.length);
        if (objArr.length == 1) {
            return f3843e;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length - 1);
        p3.g.d(objArrCopyOf, "copyOf(...)");
        l.P(objArr, objArrCopyOf, i4, i4 + 1, objArr.length);
        return new h(objArrCopyOf);
    }

    @Override // java.util.List
    public final Object get(int i4) {
        a.a.i(i4, a());
        return this.f3844d[i4];
    }

    @Override // z.b
    public final b h(int i4, Object obj) {
        Object[] objArr = this.f3844d;
        a.a.i(i4, objArr.length);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        p3.g.d(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i4] = obj;
        return new h(objArrCopyOf);
    }

    @Override // e3.e, java.util.List
    public final int indexOf(Object obj) {
        return l.W(this.f3844d, obj);
    }

    @Override // e3.e, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.f3844d;
        p3.g.e(objArr, "<this>");
        if (obj == null) {
            int length = objArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i4 = length - 1;
                    if (objArr[length] == null) {
                        return length;
                    }
                    if (i4 < 0) {
                        break;
                    }
                    length = i4;
                }
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i5 = length2 - 1;
                    if (obj.equals(objArr[length2])) {
                        return length2;
                    }
                    if (i5 < 0) {
                        break;
                    }
                    length2 = i5;
                }
            }
        }
        return -1;
    }

    @Override // e3.e, java.util.List
    public final ListIterator listIterator(int i4) {
        Object[] objArr = this.f3844d;
        a.a.k(i4, objArr.length);
        return new c(objArr, i4, objArr.length);
    }
}
