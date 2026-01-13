package k3;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import v3.h;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class d implements Map, Serializable, w3.d {
    private static final d A;

    /* renamed from: z, reason: collision with root package name */
    public static final a f3335z = new a(null);

    /* renamed from: m, reason: collision with root package name */
    private Object[] f3336m;

    /* renamed from: n, reason: collision with root package name */
    private Object[] f3337n;

    /* renamed from: o, reason: collision with root package name */
    private int[] f3338o;

    /* renamed from: p, reason: collision with root package name */
    private int[] f3339p;

    /* renamed from: q, reason: collision with root package name */
    private int f3340q;

    /* renamed from: r, reason: collision with root package name */
    private int f3341r;

    /* renamed from: s, reason: collision with root package name */
    private int f3342s;

    /* renamed from: t, reason: collision with root package name */
    private int f3343t;

    /* renamed from: u, reason: collision with root package name */
    private int f3344u;

    /* renamed from: v, reason: collision with root package name */
    private k3.f f3345v;

    /* renamed from: w, reason: collision with root package name */
    private g f3346w;

    /* renamed from: x, reason: collision with root package name */
    private k3.e f3347x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f3348y;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(h hVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int c(int i5) {
            return Integer.highestOneBit(y3.g.e(i5, 1) * 3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int d(int i5) {
            return Integer.numberOfLeadingZeros(i5) + 1;
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b extends C0062d implements Iterator, w3.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(d dVar) {
            super(dVar);
            n.e(dVar, "map");
        }

        @Override // java.util.Iterator
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public c next() {
            b();
            if (c() >= h().f3341r) {
                throw new NoSuchElementException();
            }
            int iC = c();
            j(iC + 1);
            k(iC);
            c cVar = new c(h(), d());
            i();
            return cVar;
        }

        public final void m(StringBuilder sb) {
            n.e(sb, "sb");
            if (c() >= h().f3341r) {
                throw new NoSuchElementException();
            }
            int iC = c();
            j(iC + 1);
            k(iC);
            Object obj = h().f3336m[d()];
            if (obj == h()) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = h().f3337n;
            n.b(objArr);
            Object obj2 = objArr[d()];
            if (obj2 == h()) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            i();
        }

        public final int n() {
            if (c() >= h().f3341r) {
                throw new NoSuchElementException();
            }
            int iC = c();
            j(iC + 1);
            k(iC);
            Object obj = h().f3336m[d()];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = h().f3337n;
            n.b(objArr);
            Object obj2 = objArr[d()];
            int iHashCode2 = iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
            i();
            return iHashCode2;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class c implements Map.Entry, w3.a {

        /* renamed from: m, reason: collision with root package name */
        private final d f3349m;

        /* renamed from: n, reason: collision with root package name */
        private final int f3350n;

        public c(d dVar, int i5) {
            n.e(dVar, "map");
            this.f3349m = dVar;
            this.f3350n = i5;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return n.a(entry.getKey(), getKey()) && n.a(entry.getValue(), getValue());
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f3349m.f3336m[this.f3350n];
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            Object[] objArr = this.f3349m.f3337n;
            n.b(objArr);
            return objArr[this.f3350n];
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object key = getKey();
            int iHashCode = key != null ? key.hashCode() : 0;
            Object value = getValue();
            return iHashCode ^ (value != null ? value.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            this.f3349m.o();
            Object[] objArrM = this.f3349m.m();
            int i5 = this.f3350n;
            Object obj2 = objArrM[i5];
            objArrM[i5] = obj;
            return obj2;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(getKey());
            sb.append('=');
            sb.append(getValue());
            return sb.toString();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: k3.d$d, reason: collision with other inner class name */
    public static class C0062d {

        /* renamed from: m, reason: collision with root package name */
        private final d f3351m;

        /* renamed from: n, reason: collision with root package name */
        private int f3352n;

        /* renamed from: o, reason: collision with root package name */
        private int f3353o;

        /* renamed from: p, reason: collision with root package name */
        private int f3354p;

        public C0062d(d dVar) {
            n.e(dVar, "map");
            this.f3351m = dVar;
            this.f3353o = -1;
            this.f3354p = dVar.f3343t;
            i();
        }

        public final void b() {
            if (this.f3351m.f3343t != this.f3354p) {
                throw new ConcurrentModificationException();
            }
        }

        public final int c() {
            return this.f3352n;
        }

        public final int d() {
            return this.f3353o;
        }

        public final d h() {
            return this.f3351m;
        }

        public final boolean hasNext() {
            return this.f3352n < this.f3351m.f3341r;
        }

        public final void i() {
            while (this.f3352n < this.f3351m.f3341r) {
                int[] iArr = this.f3351m.f3338o;
                int i5 = this.f3352n;
                if (iArr[i5] >= 0) {
                    return;
                } else {
                    this.f3352n = i5 + 1;
                }
            }
        }

        public final void j(int i5) {
            this.f3352n = i5;
        }

        public final void k(int i5) {
            this.f3353o = i5;
        }

        public final void remove() {
            b();
            if (this.f3353o == -1) {
                throw new IllegalStateException("Call next() before removing element from the iterator.");
            }
            this.f3351m.o();
            this.f3351m.M(this.f3353o);
            this.f3353o = -1;
            this.f3354p = this.f3351m.f3343t;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class e extends C0062d implements Iterator, w3.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(d dVar) {
            super(dVar);
            n.e(dVar, "map");
        }

        @Override // java.util.Iterator
        public Object next() {
            b();
            if (c() >= h().f3341r) {
                throw new NoSuchElementException();
            }
            int iC = c();
            j(iC + 1);
            k(iC);
            Object obj = h().f3336m[d()];
            i();
            return obj;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class f extends C0062d implements Iterator, w3.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(d dVar) {
            super(dVar);
            n.e(dVar, "map");
        }

        @Override // java.util.Iterator
        public Object next() {
            b();
            if (c() >= h().f3341r) {
                throw new NoSuchElementException();
            }
            int iC = c();
            j(iC + 1);
            k(iC);
            Object[] objArr = h().f3337n;
            n.b(objArr);
            Object obj = objArr[d()];
            i();
            return obj;
        }
    }

    static {
        d dVar = new d(0);
        dVar.f3348y = true;
        A = dVar;
    }

    private d(Object[] objArr, Object[] objArr2, int[] iArr, int[] iArr2, int i5, int i6) {
        this.f3336m = objArr;
        this.f3337n = objArr2;
        this.f3338o = iArr;
        this.f3339p = iArr2;
        this.f3340q = i5;
        this.f3341r = i6;
        this.f3342s = f3335z.d(A());
    }

    private final int A() {
        return this.f3339p.length;
    }

    private final int E(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.f3342s;
    }

    private final boolean G(Collection collection) {
        boolean z4 = false;
        if (collection.isEmpty()) {
            return false;
        }
        u(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (H((Map.Entry) it.next())) {
                z4 = true;
            }
        }
        return z4;
    }

    private final boolean H(Map.Entry entry) {
        int iL = l(entry.getKey());
        Object[] objArrM = m();
        if (iL >= 0) {
            objArrM[iL] = entry.getValue();
            return true;
        }
        int i5 = (-iL) - 1;
        if (n.a(entry.getValue(), objArrM[i5])) {
            return false;
        }
        objArrM[i5] = entry.getValue();
        return true;
    }

    private final boolean I(int i5) {
        int iE = E(this.f3336m[i5]);
        int i6 = this.f3340q;
        while (true) {
            int[] iArr = this.f3339p;
            if (iArr[iE] == 0) {
                iArr[iE] = i5 + 1;
                this.f3338o[i5] = iE;
                return true;
            }
            i6--;
            if (i6 < 0) {
                return false;
            }
            iE = iE == 0 ? A() - 1 : iE - 1;
        }
    }

    private final void J() {
        this.f3343t++;
    }

    private final void K(int i5) {
        J();
        int i6 = 0;
        if (this.f3341r > size()) {
            p(false);
        }
        this.f3339p = new int[i5];
        this.f3342s = f3335z.d(i5);
        while (i6 < this.f3341r) {
            int i7 = i6 + 1;
            if (!I(i6)) {
                throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
            }
            i6 = i7;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M(int i5) {
        k3.c.f(this.f3336m, i5);
        Object[] objArr = this.f3337n;
        if (objArr != null) {
            k3.c.f(objArr, i5);
        }
        N(this.f3338o[i5]);
        this.f3338o[i5] = -1;
        this.f3344u = size() - 1;
        J();
    }

    private final void N(int i5) {
        int iH = y3.g.h(this.f3340q * 2, A() / 2);
        int i6 = 0;
        int i7 = i5;
        do {
            i5 = i5 == 0 ? A() - 1 : i5 - 1;
            i6++;
            if (i6 > this.f3340q) {
                this.f3339p[i7] = 0;
                return;
            }
            int[] iArr = this.f3339p;
            int i8 = iArr[i5];
            if (i8 == 0) {
                iArr[i7] = 0;
                return;
            }
            if (i8 < 0) {
                iArr[i7] = -1;
            } else {
                int i9 = i8 - 1;
                if (((E(this.f3336m[i9]) - i5) & (A() - 1)) >= i6) {
                    this.f3339p[i7] = i8;
                    this.f3338o[i9] = i7;
                }
                iH--;
            }
            i7 = i5;
            i6 = 0;
            iH--;
        } while (iH >= 0);
        this.f3339p[i7] = -1;
    }

    private final boolean Q(int i5) {
        int iY = y();
        int i6 = this.f3341r;
        int i7 = iY - i6;
        int size = i6 - size();
        return i7 < i5 && i7 + size >= i5 && size >= y() / 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object[] m() {
        Object[] objArr = this.f3337n;
        if (objArr != null) {
            return objArr;
        }
        Object[] objArrD = k3.c.d(y());
        this.f3337n = objArrD;
        return objArrD;
    }

    private final void p(boolean z4) {
        int i5;
        Object[] objArr = this.f3337n;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i5 = this.f3341r;
            if (i6 >= i5) {
                break;
            }
            int[] iArr = this.f3338o;
            int i8 = iArr[i6];
            if (i8 >= 0) {
                Object[] objArr2 = this.f3336m;
                objArr2[i7] = objArr2[i6];
                if (objArr != null) {
                    objArr[i7] = objArr[i6];
                }
                if (z4) {
                    iArr[i7] = i8;
                    this.f3339p[i8] = i7 + 1;
                }
                i7++;
            }
            i6++;
        }
        k3.c.g(this.f3336m, i7, i5);
        if (objArr != null) {
            k3.c.g(objArr, i7, this.f3341r);
        }
        this.f3341r = i7;
    }

    private final boolean s(Map map) {
        return size() == map.size() && q(map.entrySet());
    }

    private final void t(int i5) {
        if (i5 < 0) {
            throw new OutOfMemoryError();
        }
        if (i5 > y()) {
            int iD = j3.b.f2941m.d(y(), i5);
            this.f3336m = k3.c.e(this.f3336m, iD);
            Object[] objArr = this.f3337n;
            this.f3337n = objArr != null ? k3.c.e(objArr, iD) : null;
            int[] iArrCopyOf = Arrays.copyOf(this.f3338o, iD);
            n.d(iArrCopyOf, "copyOf(...)");
            this.f3338o = iArrCopyOf;
            int iC = f3335z.c(iD);
            if (iC > A()) {
                K(iC);
            }
        }
    }

    private final void u(int i5) {
        if (Q(i5)) {
            p(true);
        } else {
            t(this.f3341r + i5);
        }
    }

    private final int w(Object obj) {
        int iE = E(obj);
        int i5 = this.f3340q;
        while (true) {
            int i6 = this.f3339p[iE];
            if (i6 == 0) {
                return -1;
            }
            if (i6 > 0) {
                int i7 = i6 - 1;
                if (n.a(this.f3336m[i7], obj)) {
                    return i7;
                }
            }
            i5--;
            if (i5 < 0) {
                return -1;
            }
            iE = iE == 0 ? A() - 1 : iE - 1;
        }
    }

    private final int x(Object obj) {
        int i5 = this.f3341r;
        while (true) {
            i5--;
            if (i5 < 0) {
                return -1;
            }
            if (this.f3338o[i5] >= 0) {
                Object[] objArr = this.f3337n;
                n.b(objArr);
                if (n.a(objArr[i5], obj)) {
                    return i5;
                }
            }
        }
    }

    public Set B() {
        k3.f fVar = this.f3345v;
        if (fVar != null) {
            return fVar;
        }
        k3.f fVar2 = new k3.f(this);
        this.f3345v = fVar2;
        return fVar2;
    }

    public int C() {
        return this.f3344u;
    }

    public Collection D() {
        g gVar = this.f3346w;
        if (gVar != null) {
            return gVar;
        }
        g gVar2 = new g(this);
        this.f3346w = gVar2;
        return gVar2;
    }

    public final e F() {
        return new e(this);
    }

    public final boolean L(Map.Entry entry) {
        n.e(entry, "entry");
        o();
        int iW = w(entry.getKey());
        if (iW < 0) {
            return false;
        }
        Object[] objArr = this.f3337n;
        n.b(objArr);
        if (!n.a(objArr[iW], entry.getValue())) {
            return false;
        }
        M(iW);
        return true;
    }

    public final boolean O(Object obj) {
        o();
        int iW = w(obj);
        if (iW < 0) {
            return false;
        }
        M(iW);
        return true;
    }

    public final boolean P(Object obj) {
        o();
        int iX = x(obj);
        if (iX < 0) {
            return false;
        }
        M(iX);
        return true;
    }

    public final f R() {
        return new f(this);
    }

    @Override // java.util.Map
    public void clear() {
        o();
        int i5 = this.f3341r - 1;
        if (i5 >= 0) {
            int i6 = 0;
            while (true) {
                int[] iArr = this.f3338o;
                int i7 = iArr[i6];
                if (i7 >= 0) {
                    this.f3339p[i7] = 0;
                    iArr[i6] = -1;
                }
                if (i6 == i5) {
                    break;
                } else {
                    i6++;
                }
            }
        }
        k3.c.g(this.f3336m, 0, this.f3341r);
        Object[] objArr = this.f3337n;
        if (objArr != null) {
            k3.c.g(objArr, 0, this.f3341r);
        }
        this.f3344u = 0;
        this.f3341r = 0;
        J();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return w(obj) >= 0;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return x(obj) >= 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return z();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof Map) && s((Map) obj);
        }
        return true;
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        int iW = w(obj);
        if (iW < 0) {
            return null;
        }
        Object[] objArr = this.f3337n;
        n.b(objArr);
        return objArr[iW];
    }

    @Override // java.util.Map
    public int hashCode() {
        b bVarV = v();
        int iN = 0;
        while (bVarV.hasNext()) {
            iN += bVarV.n();
        }
        return iN;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return B();
    }

    public final int l(Object obj) {
        o();
        while (true) {
            int iE = E(obj);
            int iH = y3.g.h(this.f3340q * 2, A() / 2);
            int i5 = 0;
            while (true) {
                int i6 = this.f3339p[iE];
                if (i6 <= 0) {
                    if (this.f3341r < y()) {
                        int i7 = this.f3341r;
                        int i8 = i7 + 1;
                        this.f3341r = i8;
                        this.f3336m[i7] = obj;
                        this.f3338o[i7] = iE;
                        this.f3339p[iE] = i8;
                        this.f3344u = size() + 1;
                        J();
                        if (i5 > this.f3340q) {
                            this.f3340q = i5;
                        }
                        return i7;
                    }
                    u(1);
                } else {
                    if (n.a(this.f3336m[i6 - 1], obj)) {
                        return -i6;
                    }
                    i5++;
                    if (i5 > iH) {
                        K(A() * 2);
                        break;
                    }
                    iE = iE == 0 ? A() - 1 : iE - 1;
                }
            }
        }
    }

    public final Map n() {
        o();
        this.f3348y = true;
        if (size() > 0) {
            return this;
        }
        d dVar = A;
        n.c(dVar, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return dVar;
    }

    public final void o() {
        if (this.f3348y) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        o();
        int iL = l(obj);
        Object[] objArrM = m();
        if (iL >= 0) {
            objArrM[iL] = obj2;
            return null;
        }
        int i5 = (-iL) - 1;
        Object obj3 = objArrM[i5];
        objArrM[i5] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        n.e(map, "from");
        o();
        G(map.entrySet());
    }

    public final boolean q(Collection collection) {
        n.e(collection, "m");
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    if (!r((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean r(Map.Entry entry) {
        n.e(entry, "entry");
        int iW = w(entry.getKey());
        if (iW < 0) {
            return false;
        }
        Object[] objArr = this.f3337n;
        n.b(objArr);
        return n.a(objArr[iW], entry.getValue());
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        o();
        int iW = w(obj);
        if (iW < 0) {
            return null;
        }
        Object[] objArr = this.f3337n;
        n.b(objArr);
        Object obj2 = objArr[iW];
        M(iW);
        return obj2;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return C();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((size() * 3) + 2);
        sb.append("{");
        b bVarV = v();
        int i5 = 0;
        while (bVarV.hasNext()) {
            if (i5 > 0) {
                sb.append(", ");
            }
            bVarV.m(sb);
            i5++;
        }
        sb.append("}");
        String string = sb.toString();
        n.d(string, "toString(...)");
        return string;
    }

    public final b v() {
        return new b(this);
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return D();
    }

    public final int y() {
        return this.f3336m.length;
    }

    public Set z() {
        k3.e eVar = this.f3347x;
        if (eVar != null) {
            return eVar;
        }
        k3.e eVar2 = new k3.e(this);
        this.f3347x = eVar2;
        return eVar2;
    }

    public d(int i5) {
        this(k3.c.d(i5), null, new int[i5], new int[f3335z.c(i5)], 2, 0);
    }
}
