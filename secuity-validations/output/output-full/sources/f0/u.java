package f0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import v.n1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class u implements Parcelable, c0, List, RandomAccess, q3.b {
    public static final Parcelable.Creator<u> CREATOR = new t();

    /* renamed from: d, reason: collision with root package name */
    public b0 f1222d;

    public u(z.b bVar) {
        h hVarK = p.k();
        b0 b0Var = new b0(hVarK.g(), bVar);
        if (!(hVarK instanceof c)) {
            b0Var.f1161b = new b0(1, bVar);
        }
        this.f1222d = b0Var;
    }

    @Override // f0.c0
    public final e0 a() {
        return this.f1222d;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i4;
        z.b bVar;
        h hVarK;
        boolean zB;
        do {
            synchronized (v.f1223a) {
                b0 b0Var = this.f1222d;
                p3.g.c(b0Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                b0 b0Var2 = (b0) p.i(b0Var);
                i4 = b0Var2.f1145d;
                bVar = b0Var2.f1144c;
            }
            p3.g.b(bVar);
            z.b bVarC = bVar.c(obj);
            if (bVarC.equals(bVar)) {
                return false;
            }
            b0 b0Var3 = this.f1222d;
            p3.g.c(b0Var3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (p.f1209c) {
                hVarK = p.k();
                zB = v.b((b0) p.w(b0Var3, this, hVarK), i4, bVarC, true);
            }
            p.n(hVarK, this);
        } while (!zB);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(final int i4, final Collection collection) {
        return v.g(this, new o3.c() { // from class: f0.s
            @Override // o3.c
            public final Object h(Object obj) {
                return Boolean.valueOf(((List) obj).addAll(i4, collection));
            }
        });
    }

    @Override // f0.c0
    public final void c(e0 e0Var) {
        e0Var.f1161b = this.f1222d;
        this.f1222d = (b0) e0Var;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        h hVarK;
        b0 b0Var = this.f1222d;
        p3.g.c(b0Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
        synchronized (p.f1209c) {
            hVarK = p.k();
            b0 b0Var2 = (b0) p.w(b0Var, this, hVarK);
            synchronized (v.f1223a) {
                b0Var2.f1144c = z.h.f3843e;
                b0Var2.f1145d++;
                b0Var2.f1146e++;
            }
        }
        p.n(hVarK, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return v.d(this).f1144c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return v.d(this).f1144c.containsAll(collection);
    }

    public final void d(int i4, int i5) {
        int i6;
        z.b bVar;
        h hVarK;
        boolean zB;
        do {
            synchronized (v.f1223a) {
                b0 b0Var = this.f1222d;
                p3.g.c(b0Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                b0 b0Var2 = (b0) p.i(b0Var);
                i6 = b0Var2.f1145d;
                bVar = b0Var2.f1144c;
            }
            p3.g.b(bVar);
            z.e eVarE = bVar.e();
            eVarE.subList(i4, i5).clear();
            z.b bVarC = eVarE.c();
            if (p3.g.a(bVarC, bVar)) {
                return;
            }
            b0 b0Var3 = this.f1222d;
            p3.g.c(b0Var3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (p.f1209c) {
                hVarK = p.k();
                zB = v.b((b0) p.w(b0Var3, this, hVarK), i6, bVarC, true);
            }
            p.n(hVarK, this);
        } while (!zB);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        return v.d(this).f1144c.get(i4);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return v.d(this).f1144c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return v.d(this).f1144c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return v.d(this).f1144c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new b1.o(this, 0);
    }

    @Override // java.util.List
    public final Object remove(int i4) {
        int i5;
        z.b bVar;
        h hVarK;
        boolean zB;
        Object obj = get(i4);
        do {
            synchronized (v.f1223a) {
                b0 b0Var = this.f1222d;
                p3.g.c(b0Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                b0 b0Var2 = (b0) p.i(b0Var);
                i5 = b0Var2.f1145d;
                bVar = b0Var2.f1144c;
            }
            p3.g.b(bVar);
            z.b bVarG = bVar.g(i4);
            if (bVarG.equals(bVar)) {
                break;
            }
            b0 b0Var3 = this.f1222d;
            p3.g.c(b0Var3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (p.f1209c) {
                hVarK = p.k();
                zB = v.b((b0) p.w(b0Var3, this, hVarK), i5, bVarG, true);
            }
            p.n(hVarK, this);
        } while (!zB);
        return obj;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i4;
        z.b bVar;
        h hVarK;
        boolean zB;
        do {
            synchronized (v.f1223a) {
                b0 b0Var = this.f1222d;
                p3.g.c(b0Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                b0 b0Var2 = (b0) p.i(b0Var);
                i4 = b0Var2.f1145d;
                bVar = b0Var2.f1144c;
            }
            p3.g.b(bVar);
            z.b bVarF = bVar.f(new r(1, collection));
            if (p3.g.a(bVarF, bVar)) {
                return false;
            }
            b0 b0Var3 = this.f1222d;
            p3.g.c(b0Var3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (p.f1209c) {
                hVarK = p.k();
                zB = v.b((b0) p.w(b0Var3, this, hVarK), i4, bVarF, true);
            }
            p.n(hVarK, this);
        } while (!zB);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return v.g(this, new r(0, collection));
    }

    @Override // java.util.List
    public final Object set(int i4, Object obj) {
        int i5;
        z.b bVar;
        h hVarK;
        boolean zB;
        Object obj2 = get(i4);
        do {
            synchronized (v.f1223a) {
                b0 b0Var = this.f1222d;
                p3.g.c(b0Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                b0 b0Var2 = (b0) p.i(b0Var);
                i5 = b0Var2.f1145d;
                bVar = b0Var2.f1144c;
            }
            p3.g.b(bVar);
            z.b bVarH = bVar.h(i4, obj);
            if (bVarH.equals(bVar)) {
                break;
            }
            b0 b0Var3 = this.f1222d;
            p3.g.c(b0Var3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (p.f1209c) {
                hVarK = p.k();
                zB = v.b((b0) p.w(b0Var3, this, hVarK), i5, bVarH, false);
            }
            p.n(hVarK, this);
        } while (!zB);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return v.d(this).f1144c.a();
    }

    @Override // java.util.List
    public final List subList(int i4, int i5) {
        if (!(i4 >= 0 && i4 <= i5 && i5 <= size())) {
            n1.a("fromIndex or toIndex are out of bounds");
        }
        return new f0(this, i4, i5);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return p3.g.j(this);
    }

    public final String toString() {
        b0 b0Var = this.f1222d;
        p3.g.c(b0Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return "SnapshotStateList(value=" + ((b0) p.i(b0Var)).f1144c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        z.b bVar = v.d(this).f1144c;
        int iA = bVar.a();
        parcel.writeInt(iA);
        for (int i5 = 0; i5 < iA; i5++) {
            parcel.writeValue(bVar.get(i5));
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i4;
        z.b bVar;
        h hVarK;
        boolean zB;
        do {
            synchronized (v.f1223a) {
                b0 b0Var = this.f1222d;
                p3.g.c(b0Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                b0 b0Var2 = (b0) p.i(b0Var);
                i4 = b0Var2.f1145d;
                bVar = b0Var2.f1144c;
            }
            p3.g.b(bVar);
            z.b bVarD = bVar.d(collection);
            if (p3.g.a(bVarD, bVar)) {
                return false;
            }
            b0 b0Var3 = this.f1222d;
            p3.g.c(b0Var3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (p.f1209c) {
                hVarK = p.k();
                zB = v.b((b0) p.w(b0Var3, this, hVarK), i4, bVarD, true);
            }
            p.n(hVarK, this);
        } while (!zB);
        return true;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i4) {
        return new b1.o(this, i4);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return p3.g.k(this, objArr);
    }

    public u() {
        this(z.h.f3843e);
    }

    @Override // java.util.List
    public final void add(int i4, Object obj) {
        int i5;
        z.b bVar;
        h hVarK;
        boolean zB;
        do {
            synchronized (v.f1223a) {
                b0 b0Var = this.f1222d;
                p3.g.c(b0Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                b0 b0Var2 = (b0) p.i(b0Var);
                i5 = b0Var2.f1145d;
                bVar = b0Var2.f1144c;
            }
            p3.g.b(bVar);
            z.b bVarB = bVar.b(i4, obj);
            if (bVarB.equals(bVar)) {
                return;
            }
            b0 b0Var3 = this.f1222d;
            p3.g.c(b0Var3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (p.f1209c) {
                hVarK = p.k();
                zB = v.b((b0) p.w(b0Var3, this, hVarK), i5, bVarB, true);
            }
            p.n(hVarK, this);
        } while (!zB);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i4;
        z.b bVar;
        h hVarK;
        boolean zB;
        do {
            synchronized (v.f1223a) {
                b0 b0Var = this.f1222d;
                p3.g.c(b0Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                b0 b0Var2 = (b0) p.i(b0Var);
                i4 = b0Var2.f1145d;
                bVar = b0Var2.f1144c;
            }
            p3.g.b(bVar);
            int iIndexOf = bVar.indexOf(obj);
            z.b bVarG = iIndexOf != -1 ? bVar.g(iIndexOf) : bVar;
            if (bVarG.equals(bVar)) {
                return false;
            }
            b0 b0Var3 = this.f1222d;
            p3.g.c(b0Var3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (p.f1209c) {
                hVarK = p.k();
                zB = v.b((b0) p.w(b0Var3, this, hVarK), i4, bVarG, true);
            }
            p.n(hVarK, this);
        } while (!zB);
        return true;
    }
}
