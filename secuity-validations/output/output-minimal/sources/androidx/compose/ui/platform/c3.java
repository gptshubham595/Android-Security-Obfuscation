package androidx.compose.ui.platform;

import android.graphics.Matrix;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class c3 extends View implements d1.j1 {

    /* renamed from: n, reason: collision with root package name */
    public static final c f577n = new c(null);

    /* renamed from: o, reason: collision with root package name */
    public static final int f578o = 8;

    /* renamed from: p, reason: collision with root package name */
    private static final u3.p f579p = b.f583n;

    /* renamed from: q, reason: collision with root package name */
    private static final ViewOutlineProvider f580q = new a();

    /* renamed from: r, reason: collision with root package name */
    private static boolean f581r;

    /* renamed from: m, reason: collision with root package name */
    private final p2 f582m;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            v3.n.c(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
            Outline outlineA = ((c3) view).f582m.a();
            v3.n.b(outlineA);
            outline.set(outlineA);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.p {

        /* renamed from: n, reason: collision with root package name */
        public static final b f583n = new b();

        b() {
            super(2);
        }

        public final void c(View view, Matrix matrix) {
            matrix.set(view.getMatrix());
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c((View) obj, (Matrix) obj2);
            return i3.x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class c {
        public /* synthetic */ c(v3.h hVar) {
            this();
        }

        public final boolean a() {
            return c3.f581r;
        }

        private c() {
        }
    }
}
