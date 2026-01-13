package b0;

import android.view.ViewParent;
import b1.i0;
import h2.o;
import i.d0;
import i.e0;
import i.h0;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import p3.g;
import u3.e;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c implements Iterator, q3.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f302d;

    /* renamed from: e, reason: collision with root package name */
    public int f303e;

    /* renamed from: f, reason: collision with root package name */
    public Object f304f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f305g;

    public c(Object obj, Map map) {
        this.f302d = 0;
        this.f304f = obj;
        this.f305g = map;
    }

    public void a() {
        ViewParent parent;
        u3.c cVar = (u3.c) this.f305g;
        if (this.f303e == -2) {
            parent = (ViewParent) ((i0) cVar.f3123b).f396f;
        } else {
            int i4 = o.f1410l;
            Object obj = this.f304f;
            g.b(obj);
            parent = ((ViewParent) obj).getParent();
        }
        this.f304f = parent;
        this.f303e = parent == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f302d) {
            case 0:
                if (this.f303e < ((Map) this.f305g).size()) {
                }
                break;
            case 1:
                break;
            case 2:
                break;
            default:
                if (this.f303e < 0) {
                    a();
                }
                if (this.f303e == 1) {
                }
                break;
        }
        return ((e) this.f304f).hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f302d) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f304f;
                this.f303e++;
                Object obj2 = ((Map) this.f305g).get(obj);
                if (obj2 != null) {
                    this.f304f = ((a) obj2).f297b;
                    return obj;
                }
                throw new ConcurrentModificationException("Hash code of an element (" + obj + ") has changed after it was added to the persistent set.");
            case 1:
                return ((e) this.f304f).next();
            case 2:
                return ((e) this.f304f).next();
            default:
                if (this.f303e < 0) {
                    a();
                }
                if (this.f303e == 0) {
                    throw new NoSuchElementException();
                }
                Object obj3 = this.f304f;
                g.c(obj3, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
                this.f303e = -1;
                return obj3;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f302d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                int i4 = this.f303e;
                if (i4 != -1) {
                    ((e0) this.f305g).f1495e.h(i4);
                    this.f303e = -1;
                    return;
                }
                return;
            case 2:
                int i5 = this.f303e;
                if (i5 != -1) {
                    ((i.i0) this.f305g).f1539e.l(i5);
                    this.f303e = -1;
                    return;
                }
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public c(u3.c cVar) {
        this.f302d = 3;
        this.f305g = cVar;
        this.f303e = -2;
    }

    public c(i.i0 i0Var) {
        this.f302d = 2;
        this.f305g = i0Var;
        this.f303e = -1;
        this.f304f = o1.b.o(new h0(i0Var, this, null));
    }

    public c(e0 e0Var) {
        this.f302d = 1;
        this.f305g = e0Var;
        this.f303e = -1;
        this.f304f = o1.b.o(new d0(e0Var, this, null));
    }
}
