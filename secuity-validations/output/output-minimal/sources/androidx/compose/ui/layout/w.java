package androidx.compose.ui.layout;

import i.k0;
import i.u0;
import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface w {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements Collection, w3.a {

        /* renamed from: m, reason: collision with root package name */
        private final k0 f440m;

        public a(k0 k0Var) {
            this.f440m = k0Var;
        }

        @Override // java.util.Collection
        public boolean addAll(Collection collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Collection
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final boolean add(Object obj) {
            return this.f440m.g(obj);
        }

        public int c() {
            return this.f440m.c();
        }

        @Override // java.util.Collection
        public final void clear() {
            this.f440m.k();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return this.f440m.a(obj);
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (!this.f440m.a(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.f440m.d();
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return this.f440m.j().iterator();
        }

        @Override // java.util.Collection
        public final boolean remove(Object obj) {
            return this.f440m.x(obj);
        }

        @Override // java.util.Collection
        public final boolean removeAll(Collection collection) {
            return this.f440m.x(collection);
        }

        @Override // java.util.Collection
        public boolean removeIf(Predicate predicate) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Collection
        public final boolean retainAll(Collection collection) {
            return this.f440m.B(collection);
        }

        @Override // java.util.Collection
        public final /* bridge */ int size() {
            return c();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            return v3.g.a(this);
        }

        @Override // java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return v3.g.b(this, objArr);
        }

        public /* synthetic */ a(k0 k0Var, int i5, v3.h hVar) {
            this((i5 & 1) != 0 ? u0.a() : k0Var);
        }
    }

    void a(a aVar);

    boolean b(Object obj, Object obj2);
}
