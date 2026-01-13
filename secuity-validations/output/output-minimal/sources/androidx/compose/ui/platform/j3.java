package androidx.compose.ui.platform;

import android.view.View;
import c4.k1;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class j3 {

    /* renamed from: a, reason: collision with root package name */
    public static final j3 f646a = new j3();

    /* renamed from: b, reason: collision with root package name */
    private static final AtomicReference f647b = new AtomicReference(i3.f640a.c());

    /* renamed from: c, reason: collision with root package name */
    public static final int f648c = 8;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends o3.l implements u3.p {

        /* renamed from: q, reason: collision with root package name */
        int f650q;

        /* renamed from: r, reason: collision with root package name */
        final /* synthetic */ v.f3 f651r;

        /* renamed from: s, reason: collision with root package name */
        final /* synthetic */ View f652s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(v.f3 f3Var, View view, m3.d dVar) {
            super(2, dVar);
            this.f651r = f3Var;
            this.f652s = view;
        }

        @Override // o3.a
        public final m3.d o(Object obj, m3.d dVar) {
            return new b(this.f651r, this.f652s, dVar);
        }

        @Override // o3.a
        public final Object r(Object obj) {
            View view;
            Object objE = n3.b.e();
            int i5 = this.f650q;
            try {
                if (i5 == 0) {
                    i3.q.b(obj);
                    v.f3 f3Var = this.f651r;
                    this.f650q = 1;
                    if (f3Var.t0(this) == objE) {
                        return objE;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i3.q.b(obj);
                }
                if (k3.f(view) == this.f651r) {
                    k3.i(this.f652s, null);
                }
                return i3.x.f2830a;
            } finally {
                if (k3.f(this.f652s) == this.f651r) {
                    k3.i(this.f652s, null);
                }
            }
        }

        @Override // u3.p
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public final Object f(c4.g0 g0Var, m3.d dVar) {
            return ((b) o(g0Var, dVar)).r(i3.x.f2830a);
        }
    }

    private j3() {
    }

    public final v.f3 a(View view) {
        v.f3 f3VarA = ((i3) f647b.get()).a(view);
        k3.i(view, f3VarA);
        view.addOnAttachStateChangeListener(new a(c4.i.b(c4.e1.f1425m, d4.f.b(view.getHandler(), "windowRecomposer cleanup").E(), null, new b(f3VarA, view, null), 2, null)));
        return f3VarA;
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements View.OnAttachStateChangeListener {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ c4.k1 f649m;

        a(c4.k1 k1Var) {
            this.f649m = k1Var;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            k1.a.a(this.f649m, null, 1, null);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
