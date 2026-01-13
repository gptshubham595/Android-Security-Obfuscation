package n0;

import android.view.KeyEvent;
import i.j0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface j extends h {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a extends v3.o implements u3.a {

        /* renamed from: n, reason: collision with root package name */
        public static final a f3563n = new a();

        a() {
            super(0);
        }

        @Override // u3.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean a() {
            return Boolean.FALSE;
        }
    }

    static /* synthetic */ boolean g(j jVar, KeyEvent keyEvent, u3.a aVar, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dispatchKeyEvent-YhN2O0w");
        }
        if ((i5 & 2) != 0) {
            aVar = a.f3563n;
        }
        return jVar.n(keyEvent, aVar);
    }

    void a();

    boolean b(androidx.compose.ui.focus.b bVar, o0.g gVar);

    void c(androidx.compose.ui.focus.j jVar);

    void d();

    o0.g e();

    i0.k f();

    void h(androidx.compose.ui.focus.j jVar);

    boolean i(KeyEvent keyEvent);

    void j(d dVar);

    void k();

    androidx.compose.ui.focus.j l();

    Boolean m(int i5, o0.g gVar, u3.l lVar);

    boolean n(KeyEvent keyEvent, u3.a aVar);

    j0 o();

    boolean p(z0.b bVar, u3.a aVar);

    boolean q(v0.c cVar, u3.a aVar);

    boolean r();

    boolean s(boolean z4, boolean z5, boolean z6, int i5);

    n u();
}
