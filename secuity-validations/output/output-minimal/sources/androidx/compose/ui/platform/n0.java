package androidx.compose.ui.platform;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import androidx.compose.ui.platform.AndroidComposeView;
import v.l;
import v.n4;
import v.r3;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class n0 {

    /* renamed from: a, reason: collision with root package name */
    private static final v.s2 f709a = v.h0.h(null, a.f715n, 1, null);

    /* renamed from: b, reason: collision with root package name */
    private static final v.s2 f710b = v.h0.j(b.f716n);

    /* renamed from: c, reason: collision with root package name */
    private static final v.s2 f711c = v.h0.i(e.f719n);

    /* renamed from: d, reason: collision with root package name */
    private static final v.s2 f712d = v.h0.j(c.f717n);

    /* renamed from: e, reason: collision with root package name */
    private static final v.s2 f713e = v.h0.j(d.f718n);

    /* renamed from: f, reason: collision with root package name */
    private static final v.s2 f714f = v.h0.j(f.f720n);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.a {

        /* renamed from: n, reason: collision with root package name */
        public static final a f715n = new a();

        a() {
            super(0);
        }

        @Override // u3.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Configuration a() {
            n0.i("LocalConfiguration");
            throw new i3.f();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.a {

        /* renamed from: n, reason: collision with root package name */
        public static final b f716n = new b();

        b() {
            super(0);
        }

        @Override // u3.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Context a() {
            n0.i("LocalContext");
            throw new i3.f();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class c extends v3.o implements u3.a {

        /* renamed from: n, reason: collision with root package name */
        public static final c f717n = new c();

        c() {
            super(0);
        }

        @Override // u3.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final i1.a a() {
            n0.i("LocalImageVectorCache");
            throw new i3.f();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class d extends v3.o implements u3.a {

        /* renamed from: n, reason: collision with root package name */
        public static final d f718n = new d();

        d() {
            super(0);
        }

        @Override // u3.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final i1.b a() {
            n0.i("LocalResourceIdCache");
            throw new i3.f();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class e extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        public static final e f719n = new e();

        e() {
            super(1);
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Resources i(v.e0 e0Var) {
            e0Var.a(n0.f());
            return ((Context) e0Var.a(n0.g())).getResources();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class f extends v3.o implements u3.a {

        /* renamed from: n, reason: collision with root package name */
        public static final f f720n = new f();

        f() {
            super(0);
        }

        @Override // u3.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final View a() {
            n0.i("LocalView");
            throw new i3.f();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class g extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ v.v1 f721n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(v.v1 v1Var) {
            super(1);
            this.f721n = v1Var;
        }

        public final void c(Configuration configuration) {
            n0.c(this.f721n, new Configuration(configuration));
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((Configuration) obj);
            return i3.x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class h extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ s1 f722n;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        public static final class a implements v.v0 {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ s1 f723a;

            public a(s1 s1Var) {
                this.f723a = s1Var;
            }

            @Override // v.v0
            public void a() {
                this.f723a.b();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(s1 s1Var) {
            super(1);
            this.f722n = s1Var;
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final v.v0 i(v.w0 w0Var) {
            return new a(this.f722n);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class i extends v3.o implements u3.p {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ AndroidComposeView f724n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ t0 f725o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ u3.p f726p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(AndroidComposeView androidComposeView, t0 t0Var, u3.p pVar) {
            super(2);
            this.f724n = androidComposeView;
            this.f725o = t0Var;
            this.f726p = pVar;
        }

        public final void c(v.l lVar, int i5) {
            if (!lVar.i((i5 & 3) != 2, i5 & 1)) {
                lVar.f();
                return;
            }
            if (v.v.L()) {
                v.v.U(1059770793, i5, -1, "androidx.compose.ui.platform.ProvideAndroidCompositionLocals.<anonymous> (AndroidCompositionLocals.android.kt:144)");
            }
            p1.a(this.f724n, this.f725o, this.f726p, lVar, 0);
            if (v.v.L()) {
                v.v.T();
            }
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c((v.l) obj, ((Number) obj2).intValue());
            return i3.x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class j extends v3.o implements u3.p {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ AndroidComposeView f727n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ u3.p f728o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ int f729p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(AndroidComposeView androidComposeView, u3.p pVar, int i5) {
            super(2);
            this.f727n = androidComposeView;
            this.f728o = pVar;
            this.f729p = i5;
        }

        public final void c(v.l lVar, int i5) {
            n0.a(this.f727n, this.f728o, lVar, v.x2.a(this.f729p | 1));
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c((v.l) obj, ((Number) obj2).intValue());
            return i3.x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class k extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ Context f730n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ l f731o;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        public static final class a implements v.v0 {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Context f732a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f733b;

            public a(Context context, l lVar) {
                this.f732a = context;
                this.f733b = lVar;
            }

            @Override // v.v0
            public void a() {
                this.f732a.getApplicationContext().unregisterComponentCallbacks(this.f733b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(Context context, l lVar) {
            super(1);
            this.f730n = context;
            this.f731o = lVar;
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final v.v0 i(v.w0 w0Var) {
            this.f730n.getApplicationContext().registerComponentCallbacks(this.f731o);
            return new a(this.f730n, this.f731o);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class l implements ComponentCallbacks2 {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ Configuration f734m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ i1.a f735n;

        l(Configuration configuration, i1.a aVar) {
            this.f734m = configuration;
            this.f735n = aVar;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
            this.f735n.b(this.f734m.updateFrom(configuration));
            this.f734m.setTo(configuration);
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
            this.f735n.a();
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i5) {
            this.f735n.a();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class m extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ Context f736n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ n f737o;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        public static final class a implements v.v0 {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Context f738a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ n f739b;

            public a(Context context, n nVar) {
                this.f738a = context;
                this.f739b = nVar;
            }

            @Override // v.v0
            public void a() {
                this.f738a.getApplicationContext().unregisterComponentCallbacks(this.f739b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(Context context, n nVar) {
            super(1);
            this.f736n = context;
            this.f737o = nVar;
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final v.v0 i(v.w0 w0Var) {
            this.f736n.getApplicationContext().registerComponentCallbacks(this.f737o);
            return new a(this.f736n, this.f737o);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class n implements ComponentCallbacks2 {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ i1.b f740m;

        n(i1.b bVar) {
            this.f740m = bVar;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
            this.f740m.a();
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
            this.f740m.a();
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i5) {
            this.f740m.a();
        }
    }

    public static final void a(AndroidComposeView androidComposeView, u3.p pVar, v.l lVar, int i5) {
        int i6;
        v.l lVarY = lVar.y(-520299287);
        if ((i5 & 6) == 0) {
            i6 = (lVarY.o(androidComposeView) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= lVarY.o(pVar) ? 32 : 16;
        }
        if (lVarY.i((i6 & 19) != 18, i6 & 1)) {
            if (v.v.L()) {
                v.v.U(-520299287, i6, -1, "androidx.compose.ui.platform.ProvideAndroidCompositionLocals (AndroidCompositionLocals.android.kt:99)");
            }
            Context context = androidComposeView.getContext();
            Object objJ = lVarY.j();
            l.a aVar = v.l.f5366a;
            if (objJ == aVar.a()) {
                objJ = n4.c(new Configuration(context.getResources().getConfiguration()), null, 2, null);
                lVarY.A(objJ);
            }
            v.v1 v1Var = (v.v1) objJ;
            Object objJ2 = lVarY.j();
            if (objJ2 == aVar.a()) {
                objJ2 = new g(v1Var);
                lVarY.A(objJ2);
            }
            androidComposeView.setConfigurationChangeObserver((u3.l) objJ2);
            Object objJ3 = lVarY.j();
            if (objJ3 == aVar.a()) {
                objJ3 = new t0(context);
                lVarY.A(objJ3);
            }
            t0 t0Var = (t0) objJ3;
            AndroidComposeView.b viewTreeOwners = androidComposeView.getViewTreeOwners();
            if (viewTreeOwners == null) {
                throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
            Object objJ4 = lVarY.j();
            if (objJ4 == aVar.a()) {
                objJ4 = u1.b(androidComposeView, viewTreeOwners.b());
                lVarY.A(objJ4);
            }
            s1 s1Var = (s1) objJ4;
            i3.x xVar = i3.x.f2830a;
            boolean zO = lVarY.o(s1Var);
            Object objJ5 = lVarY.j();
            if (zO || objJ5 == aVar.a()) {
                objJ5 = new h(s1Var);
                lVarY.A(objJ5);
            }
            v.z0.a(xVar, (u3.l) objJ5, lVarY, 6);
            Object objJ6 = lVarY.j();
            if (objJ6 == aVar.a()) {
                objJ6 = f2.f625a.a(context) ? new q1(androidComposeView.getView()) : new o2();
                lVarY.A(objJ6);
            }
            v.h0.d(new v.t2[]{f709a.d(b(v1Var)), f710b.d(context), t2.b.c().d(viewTreeOwners.a()), b3.b.c().d(viewTreeOwners.b()), e0.e.e().d(s1Var), f714f.d(androidComposeView.getView()), f712d.d(j(context, b(v1Var), lVarY, 0)), f713e.d(k(context, lVarY, 0)), p1.h().d(Boolean.valueOf(((Boolean) lVarY.q(p1.i())).booleanValue() | androidComposeView.getScrollCaptureInProgress$ui_release())), p1.e().d((t0.a) objJ6)}, d0.f.d(1059770793, true, new i(androidComposeView, t0Var, pVar), lVarY, 54), lVarY, v.t2.f5476i | 48);
            if (v.v.L()) {
                v.v.T();
            }
        } else {
            lVarY.f();
        }
        r3 r3VarO = lVarY.O();
        if (r3VarO != null) {
            r3VarO.a(new j(androidComposeView, pVar, i5));
        }
    }

    private static final Configuration b(v.v1 v1Var) {
        return (Configuration) v1Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(v.v1 v1Var, Configuration configuration) {
        v1Var.setValue(configuration);
    }

    public static final v.s2 f() {
        return f709a;
    }

    public static final v.s2 g() {
        return f710b;
    }

    public static final v.s2 h() {
        return f714f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void i(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    private static final i1.a j(Context context, Configuration configuration, v.l lVar, int i5) {
        if (v.v.L()) {
            v.v.U(-485908294, i5, -1, "androidx.compose.ui.platform.obtainImageVectorCache (AndroidCompositionLocals.android.kt:180)");
        }
        Object objJ = lVar.j();
        l.a aVar = v.l.f5366a;
        if (objJ == aVar.a()) {
            objJ = new i1.a();
            lVar.A(objJ);
        }
        i1.a aVar2 = (i1.a) objJ;
        Object objJ2 = lVar.j();
        Object obj = objJ2;
        if (objJ2 == aVar.a()) {
            Configuration configuration2 = new Configuration();
            if (configuration != null) {
                configuration2.setTo(configuration);
            }
            lVar.A(configuration2);
            obj = configuration2;
        }
        Configuration configuration3 = (Configuration) obj;
        Object objJ3 = lVar.j();
        if (objJ3 == aVar.a()) {
            objJ3 = new l(configuration3, aVar2);
            lVar.A(objJ3);
        }
        l lVar2 = (l) objJ3;
        boolean zO = lVar.o(context);
        Object objJ4 = lVar.j();
        if (zO || objJ4 == aVar.a()) {
            objJ4 = new k(context, lVar2);
            lVar.A(objJ4);
        }
        v.z0.a(aVar2, (u3.l) objJ4, lVar, 0);
        if (v.v.L()) {
            v.v.T();
        }
        return aVar2;
    }

    private static final i1.b k(Context context, v.l lVar, int i5) {
        if (v.v.L()) {
            v.v.U(-1348507246, i5, -1, "androidx.compose.ui.platform.obtainResourceIdCache (AndroidCompositionLocals.android.kt:150)");
        }
        Object objJ = lVar.j();
        l.a aVar = v.l.f5366a;
        if (objJ == aVar.a()) {
            objJ = new i1.b();
            lVar.A(objJ);
        }
        i1.b bVar = (i1.b) objJ;
        Object objJ2 = lVar.j();
        if (objJ2 == aVar.a()) {
            objJ2 = new n(bVar);
            lVar.A(objJ2);
        }
        n nVar = (n) objJ2;
        boolean zO = lVar.o(context);
        Object objJ3 = lVar.j();
        if (zO || objJ3 == aVar.a()) {
            objJ3 = new m(context, nVar);
            lVar.A(objJ3);
        }
        v.z0.a(bVar, (u3.l) objJ3, lVar, 0);
        if (v.v.L()) {
            v.v.T();
        }
        return bVar;
    }
}
