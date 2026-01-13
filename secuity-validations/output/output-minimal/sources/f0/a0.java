package f0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.a0;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import v.o2;
import y.e;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a0 implements Parcelable, k0, List, RandomAccess, w3.c {

    /* renamed from: m, reason: collision with root package name */
    private m0 f1998m;

    /* renamed from: n, reason: collision with root package name */
    public static final b f1997n = new b(null);
    public static final Parcelable.Creator<a0> CREATOR = new a();

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements Parcelable.ClassLoaderCreator {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object d(Parcel parcel, ClassLoader classLoader, int i5) {
            return parcel.readValue(classLoader);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public a0 createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public a0 createFromParcel(final Parcel parcel, final ClassLoader classLoader) {
            if (classLoader == null) {
                classLoader = a.class.getClassLoader();
            }
            return b0.a(parcel.readInt(), new u3.l() { // from class: f0.z
                @Override // u3.l
                public final Object i(Object obj) {
                    return a0.a.d(parcel, classLoader, ((Integer) obj).intValue());
                }
            });
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public a0[] newArray(int i5) {
            return new a0[i5];
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b {
        public /* synthetic */ b(v3.h hVar) {
            this();
        }

        private b() {
        }
    }

    public a0(y.e eVar) {
        this.f1998m = b0.l(this, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(int i5, Collection collection, List list) {
        return list.addAll(i5, collection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(Collection collection, List list) {
        return list.retainAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(Object obj) {
        int iJ;
        y.e eVarI;
        l lVarC;
        boolean zF;
        do {
            synchronized (b0.f2002a) {
                m0 m0VarC = c();
                v3.n.c(m0VarC, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                j0 j0Var = (j0) v.K((j0) m0VarC);
                iJ = j0Var.j();
                eVarI = j0Var.i();
                i3.x xVar = i3.x.f2830a;
            }
            v3.n.b(eVarI);
            y.e eVarAdd = eVarI.add(obj);
            if (v3.n.a(eVarAdd, eVarI)) {
                return false;
            }
            m0 m0VarC2 = c();
            v3.n.c(m0VarC2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            j0 j0Var2 = (j0) m0VarC2;
            synchronized (v.O()) {
                lVarC = l.f2063e.c();
                zF = b0.f((j0) v.p0(j0Var2, this, lVarC), iJ, eVarAdd, true);
            }
            v.X(lVarC, this);
        } while (!zF);
        return true;
    }

    @Override // java.util.List
    public boolean addAll(final int i5, final Collection collection) {
        return b0.k(this, new u3.l() { // from class: f0.y
            @Override // u3.l
            public final Object i(Object obj) {
                return Boolean.valueOf(a0.h(i5, collection, (List) obj));
            }
        });
    }

    @Override // f0.k0
    public m0 c() {
        return this.f1998m;
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        l lVarC;
        m0 m0VarC = c();
        v3.n.c(m0VarC, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
        j0 j0Var = (j0) m0VarC;
        synchronized (v.O()) {
            lVarC = l.f2063e.c();
            j0 j0Var2 = (j0) v.p0(j0Var, this, lVarC);
            synchronized (b0.f2002a) {
                j0Var2.l(y.a.a());
                j0Var2.m(j0Var2.j() + 1);
                j0Var2.n(j0Var2.k() + 1);
            }
        }
        v.X(lVarC, this);
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return b0.g(this).i().contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection collection) {
        return b0.g(this).i().containsAll(collection);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.util.List
    public Object get(int i5) {
        return b0.g(this).i().get(i5);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return b0.g(this).i().indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return b0.g(this).i().isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator();
    }

    public int j() {
        return b0.g(this).i().size();
    }

    public Object k(int i5) {
        int iJ;
        y.e eVarI;
        l lVarC;
        boolean zF;
        Object obj = get(i5);
        do {
            synchronized (b0.f2002a) {
                m0 m0VarC = c();
                v3.n.c(m0VarC, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                j0 j0Var = (j0) v.K((j0) m0VarC);
                iJ = j0Var.j();
                eVarI = j0Var.i();
                i3.x xVar = i3.x.f2830a;
            }
            v3.n.b(eVarI);
            y.e eVarE = eVarI.e(i5);
            if (v3.n.a(eVarE, eVarI)) {
                return obj;
            }
            m0 m0VarC2 = c();
            v3.n.c(m0VarC2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            j0 j0Var2 = (j0) m0VarC2;
            synchronized (v.O()) {
                lVarC = l.f2063e.c();
                zF = b0.f((j0) v.p0(j0Var2, this, lVarC), iJ, eVarE, true);
            }
            v.X(lVarC, this);
        } while (!zF);
        return obj;
    }

    public final void l(int i5, int i6) {
        int iJ;
        y.e eVarI;
        l lVarC;
        boolean zF;
        do {
            synchronized (b0.f2002a) {
                m0 m0VarC = c();
                v3.n.c(m0VarC, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                j0 j0Var = (j0) v.K((j0) m0VarC);
                iJ = j0Var.j();
                eVarI = j0Var.i();
                i3.x xVar = i3.x.f2830a;
            }
            v3.n.b(eVarI);
            e.a aVarBuilder = eVarI.builder();
            aVarBuilder.subList(i5, i6).clear();
            y.e eVarBuild = aVarBuilder.build();
            if (v3.n.a(eVarBuild, eVarI)) {
                return;
            }
            m0 m0VarC2 = c();
            v3.n.c(m0VarC2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            j0 j0Var2 = (j0) m0VarC2;
            synchronized (v.O()) {
                lVarC = l.f2063e.c();
                zF = b0.f((j0) v.p0(j0Var2, this, lVarC), iJ, eVarBuild, true);
            }
            v.X(lVarC, this);
        } while (!zF);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return b0.g(this).i().lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return new i0(this, 0);
    }

    public final int n(Collection collection, int i5, int i6) {
        int iJ;
        y.e eVarI;
        l lVarC;
        boolean zF;
        int size = size();
        do {
            synchronized (b0.f2002a) {
                m0 m0VarC = c();
                v3.n.c(m0VarC, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                j0 j0Var = (j0) v.K((j0) m0VarC);
                iJ = j0Var.j();
                eVarI = j0Var.i();
                i3.x xVar = i3.x.f2830a;
            }
            v3.n.b(eVarI);
            e.a aVarBuilder = eVarI.builder();
            aVarBuilder.subList(i5, i6).retainAll(collection);
            y.e eVarBuild = aVarBuilder.build();
            if (v3.n.a(eVarBuild, eVarI)) {
                break;
            }
            m0 m0VarC2 = c();
            v3.n.c(m0VarC2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            j0 j0Var2 = (j0) m0VarC2;
            synchronized (v.O()) {
                lVarC = l.f2063e.c();
                zF = b0.f((j0) v.p0(j0Var2, this, lVarC), iJ, eVarBuild, true);
            }
            v.X(lVarC, this);
        } while (!zF);
        return size - size();
    }

    @Override // f0.k0
    public void o(m0 m0Var) {
        m0Var.g(c());
        v3.n.c(m0Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        this.f1998m = (j0) m0Var;
    }

    public final List p() {
        return b0.g(this).i();
    }

    @Override // java.util.List
    public final /* bridge */ Object remove(int i5) {
        return k(i5);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        int iJ;
        y.e eVarI;
        l lVarC;
        boolean zF;
        do {
            synchronized (b0.f2002a) {
                m0 m0VarC = c();
                v3.n.c(m0VarC, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                j0 j0Var = (j0) v.K((j0) m0VarC);
                iJ = j0Var.j();
                eVarI = j0Var.i();
                i3.x xVar = i3.x.f2830a;
            }
            v3.n.b(eVarI);
            y.e eVarRemoveAll = eVarI.removeAll(collection);
            if (v3.n.a(eVarRemoveAll, eVarI)) {
                return false;
            }
            m0 m0VarC2 = c();
            v3.n.c(m0VarC2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            j0 j0Var2 = (j0) m0VarC2;
            synchronized (v.O()) {
                lVarC = l.f2063e.c();
                zF = b0.f((j0) v.p0(j0Var2, this, lVarC), iJ, eVarRemoveAll, true);
            }
            v.X(lVarC, this);
        } while (!zF);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(final Collection collection) {
        return b0.k(this, new u3.l() { // from class: f0.x
            @Override // u3.l
            public final Object i(Object obj) {
                return Boolean.valueOf(a0.m(collection, (List) obj));
            }
        });
    }

    @Override // java.util.List
    public Object set(int i5, Object obj) {
        int iJ;
        y.e eVarI;
        l lVarC;
        boolean zF;
        Object obj2 = get(i5);
        do {
            synchronized (b0.f2002a) {
                m0 m0VarC = c();
                v3.n.c(m0VarC, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                j0 j0Var = (j0) v.K((j0) m0VarC);
                iJ = j0Var.j();
                eVarI = j0Var.i();
                i3.x xVar = i3.x.f2830a;
            }
            v3.n.b(eVarI);
            y.e eVar = eVarI.set(i5, obj);
            if (v3.n.a(eVar, eVarI)) {
                return obj2;
            }
            m0 m0VarC2 = c();
            v3.n.c(m0VarC2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            j0 j0Var2 = (j0) m0VarC2;
            synchronized (v.O()) {
                lVarC = l.f2063e.c();
                zF = b0.f((j0) v.p0(j0Var2, this, lVarC), iJ, eVar, false);
            }
            v.X(lVarC, this);
        } while (!zF);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return j();
    }

    @Override // java.util.List
    public List subList(int i5, int i6) {
        if (!(i5 >= 0 && i5 <= i6 && i6 <= size())) {
            o2.a("fromIndex or toIndex are out of bounds");
        }
        return new n0(this, i5, i6);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return v3.g.a(this);
    }

    public String toString() {
        m0 m0VarC = c();
        v3.n.c(m0VarC, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return "SnapshotStateList(value=" + ((j0) v.K((j0) m0VarC)).i() + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        List listP = p();
        int size = listP.size();
        parcel.writeInt(size);
        for (int i6 = 0; i6 < size; i6++) {
            parcel.writeValue(listP.get(i6));
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection collection) {
        int iJ;
        y.e eVarI;
        l lVarC;
        boolean zF;
        do {
            synchronized (b0.f2002a) {
                m0 m0VarC = c();
                v3.n.c(m0VarC, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                j0 j0Var = (j0) v.K((j0) m0VarC);
                iJ = j0Var.j();
                eVarI = j0Var.i();
                i3.x xVar = i3.x.f2830a;
            }
            v3.n.b(eVarI);
            y.e eVarAddAll = eVarI.addAll(collection);
            if (v3.n.a(eVarAddAll, eVarI)) {
                return false;
            }
            m0 m0VarC2 = c();
            v3.n.c(m0VarC2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            j0 j0Var2 = (j0) m0VarC2;
            synchronized (v.O()) {
                lVarC = l.f2063e.c();
                zF = b0.f((j0) v.p0(j0Var2, this, lVarC), iJ, eVarAddAll, true);
            }
            v.X(lVarC, this);
        } while (!zF);
        return true;
    }

    @Override // java.util.List
    public ListIterator listIterator(int i5) {
        return new i0(this, i5);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        int iJ;
        y.e eVarI;
        l lVarC;
        boolean zF;
        do {
            synchronized (b0.f2002a) {
                m0 m0VarC = c();
                v3.n.c(m0VarC, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                j0 j0Var = (j0) v.K((j0) m0VarC);
                iJ = j0Var.j();
                eVarI = j0Var.i();
                i3.x xVar = i3.x.f2830a;
            }
            v3.n.b(eVarI);
            y.e eVarRemove = eVarI.remove(obj);
            if (v3.n.a(eVarRemove, eVarI)) {
                return false;
            }
            m0 m0VarC2 = c();
            v3.n.c(m0VarC2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            j0 j0Var2 = (j0) m0VarC2;
            synchronized (v.O()) {
                lVarC = l.f2063e.c();
                zF = b0.f((j0) v.p0(j0Var2, this, lVarC), iJ, eVarRemove, true);
            }
            v.X(lVarC, this);
        } while (!zF);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return v3.g.b(this, objArr);
    }

    public a0() {
        this(y.a.a());
    }

    @Override // java.util.List
    public void add(int i5, Object obj) {
        int iJ;
        y.e eVarI;
        l lVarC;
        boolean zF;
        do {
            synchronized (b0.f2002a) {
                m0 m0VarC = c();
                v3.n.c(m0VarC, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                j0 j0Var = (j0) v.K((j0) m0VarC);
                iJ = j0Var.j();
                eVarI = j0Var.i();
                i3.x xVar = i3.x.f2830a;
            }
            v3.n.b(eVarI);
            y.e eVarAdd = eVarI.add(i5, obj);
            if (v3.n.a(eVarAdd, eVarI)) {
                return;
            }
            m0 m0VarC2 = c();
            v3.n.c(m0VarC2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            j0 j0Var2 = (j0) m0VarC2;
            synchronized (v.O()) {
                lVarC = l.f2063e.c();
                zF = b0.f((j0) v.p0(j0Var2, this, lVarC), iJ, eVarAdd, true);
            }
            v.X(lVarC, this);
        } while (!zF);
    }
}
