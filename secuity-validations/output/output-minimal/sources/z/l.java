package z;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import y.e;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class l extends c implements y.c {

    /* renamed from: o, reason: collision with root package name */
    public static final a f6239o = new a(null);

    /* renamed from: p, reason: collision with root package name */
    public static final int f6240p = 8;

    /* renamed from: q, reason: collision with root package name */
    private static final l f6241q = new l(new Object[0]);

    /* renamed from: n, reason: collision with root package name */
    private final Object[] f6242n;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final l a() {
            return l.f6241q;
        }

        private a() {
        }
    }

    public l(Object[] objArr) {
        this.f6242n = objArr;
        c0.a.a(objArr.length <= 32);
    }

    private final Object[] i(int i5) {
        return new Object[i5];
    }

    @Override // java.util.Collection, java.util.List, y.e
    public y.e add(Object obj) {
        if (size() >= 32) {
            return new f(this.f6242n, n.c(obj), size() + 1, 0);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f6242n, size() + 1);
        v3.n.d(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[size()] = obj;
        return new l(objArrCopyOf);
    }

    @Override // z.c, java.util.Collection, java.util.List, y.e
    public y.e addAll(Collection collection) {
        if (size() + collection.size() > 32) {
            e.a aVarBuilder = builder();
            aVarBuilder.addAll(collection);
            return aVarBuilder.build();
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f6242n, size() + collection.size());
        v3.n.d(objArrCopyOf, "copyOf(...)");
        int size = size();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[size] = it.next();
            size++;
        }
        return new l(objArrCopyOf);
    }

    @Override // j3.a
    public int b() {
        return this.f6242n.length;
    }

    @Override // y.e
    public e.a builder() {
        return new h(this, null, this.f6242n, 0);
    }

    @Override // y.e
    public y.e e(int i5) {
        c0.d.a(i5, size());
        if (size() == 1) {
            return f6241q;
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f6242n, size() - 1);
        v3.n.d(objArrCopyOf, "copyOf(...)");
        j3.k.g(this.f6242n, objArrCopyOf, i5, i5 + 1, size());
        return new l(objArrCopyOf);
    }

    @Override // y.e
    public y.e f(u3.l lVar) {
        Object[] objArrCopyOf = this.f6242n;
        int size = size();
        int size2 = size();
        boolean z4 = false;
        for (int i5 = 0; i5 < size2; i5++) {
            Object obj = this.f6242n[i5];
            if (((Boolean) lVar.i(obj)).booleanValue()) {
                if (!z4) {
                    Object[] objArr = this.f6242n;
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    v3.n.d(objArrCopyOf, "copyOf(...)");
                    z4 = true;
                    size = i5;
                }
            } else if (z4) {
                objArrCopyOf[size] = obj;
                size++;
            }
        }
        return size == size() ? this : size == 0 ? f6241q : new l(j3.k.l(objArrCopyOf, 0, size));
    }

    @Override // j3.b, java.util.List
    public Object get(int i5) {
        c0.d.a(i5, size());
        return this.f6242n[i5];
    }

    @Override // j3.b, java.util.List
    public int indexOf(Object obj) {
        return j3.k.D(this.f6242n, obj);
    }

    @Override // j3.b, java.util.List
    public int lastIndexOf(Object obj) {
        return j3.k.H(this.f6242n, obj);
    }

    @Override // j3.b, java.util.List
    public ListIterator listIterator(int i5) {
        c0.d.b(i5, size());
        return new d(this.f6242n, i5, size());
    }

    @Override // j3.b, java.util.List
    public y.e set(int i5, Object obj) {
        c0.d.a(i5, size());
        Object[] objArr = this.f6242n;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        v3.n.d(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i5] = obj;
        return new l(objArrCopyOf);
    }

    @Override // java.util.List, y.e
    public y.e add(int i5, Object obj) {
        c0.d.b(i5, size());
        if (i5 == size()) {
            return add(obj);
        }
        if (size() < 32) {
            Object[] objArrI = i(size() + 1);
            j3.k.k(this.f6242n, objArrI, 0, 0, i5, 6, null);
            j3.k.g(this.f6242n, objArrI, i5 + 1, i5, size());
            objArrI[i5] = obj;
            return new l(objArrI);
        }
        Object[] objArr = this.f6242n;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        v3.n.d(objArrCopyOf, "copyOf(...)");
        j3.k.g(this.f6242n, objArrCopyOf, i5 + 1, i5, size() - 1);
        objArrCopyOf[i5] = obj;
        return new f(objArrCopyOf, n.c(this.f6242n[31]), size() + 1, 0);
    }
}
