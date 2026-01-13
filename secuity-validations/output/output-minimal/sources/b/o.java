package b;

import a3.f;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.k;
import androidx.lifecycle.l0;
import androidx.lifecycle.n0;
import androidx.lifecycle.o0;
import androidx.lifecycle.p0;
import b.o;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class o extends c2.a implements androidx.lifecycle.o, n0, androidx.lifecycle.i, a3.i, h0, y2.d, e0 {
    private static final b I = new b(null);
    private final CopyOnWriteArrayList A;
    private final CopyOnWriteArrayList B;
    private final CopyOnWriteArrayList C;
    private boolean D;
    private boolean E;
    private final i3.g F;
    private final i3.g G;
    private final i3.g H;

    /* renamed from: o, reason: collision with root package name */
    private final d.a f1286o = new d.a();

    /* renamed from: p, reason: collision with root package name */
    private final k2.e f1287p = new k2.e(new Runnable() { // from class: b.f
        @Override // java.lang.Runnable
        public final void run() {
            o.M(this.f1263m);
        }
    });

    /* renamed from: q, reason: collision with root package name */
    private final a3.h f1288q;

    /* renamed from: r, reason: collision with root package name */
    private androidx.lifecycle.m0 f1289r;

    /* renamed from: s, reason: collision with root package name */
    private final d f1290s;

    /* renamed from: t, reason: collision with root package name */
    private final i3.g f1291t;

    /* renamed from: u, reason: collision with root package name */
    private int f1292u;

    /* renamed from: v, reason: collision with root package name */
    private final AtomicInteger f1293v;

    /* renamed from: w, reason: collision with root package name */
    private final e.c f1294w;

    /* renamed from: x, reason: collision with root package name */
    private final CopyOnWriteArrayList f1295x;

    /* renamed from: y, reason: collision with root package name */
    private final CopyOnWriteArrayList f1296y;

    /* renamed from: z, reason: collision with root package name */
    private final CopyOnWriteArrayList f1297z;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements androidx.lifecycle.m {
        a() {
        }

        @Override // androidx.lifecycle.m
        public void n(androidx.lifecycle.o oVar, k.a aVar) {
            v3.n.e(oVar, "source");
            v3.n.e(aVar, "event");
            o.this.D();
            o.this.f().c(this);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class b {
        public /* synthetic */ b(v3.h hVar) {
            this();
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        private Object f1299a;

        /* renamed from: b, reason: collision with root package name */
        private androidx.lifecycle.m0 f1300b;

        public final androidx.lifecycle.m0 a() {
            return this.f1300b;
        }

        public final void b(Object obj) {
            this.f1299a = obj;
        }

        public final void c(androidx.lifecycle.m0 m0Var) {
            this.f1300b = m0Var;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private interface d extends Executor {
        void d();

        void g(View view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    final class e implements d, ViewTreeObserver.OnDrawListener, Runnable {

        /* renamed from: m, reason: collision with root package name */
        private final long f1301m = SystemClock.uptimeMillis() + 10000;

        /* renamed from: n, reason: collision with root package name */
        private Runnable f1302n;

        /* renamed from: o, reason: collision with root package name */
        private boolean f1303o;

        public e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(e eVar) {
            Runnable runnable = eVar.f1302n;
            if (runnable != null) {
                v3.n.b(runnable);
                runnable.run();
                eVar.f1302n = null;
            }
        }

        @Override // b.o.d
        public void d() {
            o.this.getWindow().getDecorView().removeCallbacks(this);
            o.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            v3.n.e(runnable, "runnable");
            this.f1302n = runnable;
            View decorView = o.this.getWindow().getDecorView();
            v3.n.d(decorView, "getDecorView(...)");
            if (!this.f1303o) {
                decorView.postOnAnimation(new Runnable() { // from class: b.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.e.b(this.f1306m);
                    }
                });
            } else if (v3.n.a(Looper.myLooper(), Looper.getMainLooper())) {
                decorView.invalidate();
            } else {
                decorView.postInvalidate();
            }
        }

        @Override // b.o.d
        public void g(View view) {
            v3.n.e(view, "view");
            if (this.f1303o) {
                return;
            }
            this.f1303o = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            Runnable runnable = this.f1302n;
            if (runnable == null) {
                if (SystemClock.uptimeMillis() > this.f1301m) {
                    this.f1303o = false;
                    o.this.getWindow().getDecorView().post(this);
                    return;
                }
                return;
            }
            runnable.run();
            this.f1302n = null;
            if (o.this.G().c()) {
                this.f1303o = false;
                o.this.getWindow().getDecorView().post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            o.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class f extends e.c {
        f() {
        }
    }

    public o() {
        a3.h hVarB = a3.h.f51c.b(this);
        this.f1288q = hVarB;
        this.f1290s = B();
        this.f1291t = i3.h.b(new u3.a() { // from class: b.g
            @Override // u3.a
            public final Object a() {
                return o.E(this.f1265m);
            }
        });
        this.f1293v = new AtomicInteger();
        this.f1294w = new f();
        this.f1295x = new CopyOnWriteArrayList();
        this.f1296y = new CopyOnWriteArrayList();
        this.f1297z = new CopyOnWriteArrayList();
        this.A = new CopyOnWriteArrayList();
        this.B = new CopyOnWriteArrayList();
        this.C = new CopyOnWriteArrayList();
        this.F = i3.h.b(new u3.a() { // from class: b.h
            @Override // u3.a
            public final Object a() {
                return o.Q(this.f1272m);
            }
        });
        if (f() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        f().a(new androidx.lifecycle.m() { // from class: b.i
            @Override // androidx.lifecycle.m
            public final void n(androidx.lifecycle.o oVar, k.a aVar) {
                o.t(this.f1273m, oVar, aVar);
            }
        });
        f().a(new androidx.lifecycle.m() { // from class: b.j
            @Override // androidx.lifecycle.m
            public final void n(androidx.lifecycle.o oVar, k.a aVar) {
                o.u(this.f1276m, oVar, aVar);
            }
        });
        f().a(new a());
        hVarB.b();
        androidx.lifecycle.d0.c(this);
        a().c("android:support:activity-result", new f.b() { // from class: b.k
            @Override // a3.f.b
            public final Bundle a() {
                return o.v(this.f1277a);
            }
        });
        A(new d.b() { // from class: b.l
            @Override // d.b
            public final void a(Context context) {
                o.w(this.f1283a, context);
            }
        });
        this.G = i3.h.b(new u3.a() { // from class: b.m
            @Override // u3.a
            public final Object a() {
                return o.C(this.f1284m);
            }
        });
        this.H = i3.h.b(new u3.a() { // from class: b.n
            @Override // u3.a
            public final Object a() {
                return o.N(this.f1285m);
            }
        });
    }

    private final d B() {
        return new e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.h0 C(o oVar) {
        return new androidx.lifecycle.h0(oVar.getApplication(), oVar, oVar.getIntent() != null ? oVar.getIntent().getExtras() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D() {
        if (this.f1289r == null) {
            c cVar = (c) getLastNonConfigurationInstance();
            if (cVar != null) {
                this.f1289r = cVar.a();
            }
            if (this.f1289r == null) {
                this.f1289r = new androidx.lifecycle.m0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 E(final o oVar) {
        return new d0(oVar.f1290s, new u3.a() { // from class: b.d
            @Override // u3.a
            public final Object a() {
                return o.F(this.f1252m);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i3.x F(o oVar) {
        oVar.reportFullyDrawn();
        return i3.x.f2830a;
    }

    private final y2.a J() {
        return (y2.a) this.F.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(o oVar) {
        oVar.L();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g0 N(final o oVar) {
        final g0 g0Var = new g0(new Runnable() { // from class: b.b
            @Override // java.lang.Runnable
            public final void run() {
                o.O(this.f1248m);
            }
        });
        if (Build.VERSION.SDK_INT >= 33) {
            if (!v3.n.a(Looper.myLooper(), Looper.getMainLooper())) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: b.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.P(this.f1249m, g0Var);
                    }
                });
                return g0Var;
            }
            oVar.y(g0Var);
        }
        return g0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(o oVar) {
        try {
            super.onBackPressed();
        } catch (IllegalStateException e5) {
            if (!v3.n.a(e5.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                throw e5;
            }
        } catch (NullPointerException e6) {
            if (!v3.n.a(e6.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                throw e6;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(o oVar, g0 g0Var) {
        oVar.y(g0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y2.a Q(o oVar) {
        y2.a aVar = new y2.a();
        oVar.H().a(aVar);
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(o oVar, androidx.lifecycle.o oVar2, k.a aVar) {
        Window window;
        View viewPeekDecorView;
        v3.n.e(oVar2, "<unused var>");
        v3.n.e(aVar, "event");
        if (aVar != k.a.ON_STOP || (window = oVar.getWindow()) == null || (viewPeekDecorView = window.peekDecorView()) == null) {
            return;
        }
        viewPeekDecorView.cancelPendingInputEvents();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(o oVar, androidx.lifecycle.o oVar2, k.a aVar) {
        v3.n.e(oVar2, "<unused var>");
        v3.n.e(aVar, "event");
        if (aVar == k.a.ON_DESTROY) {
            oVar.f1286o.b();
            if (!oVar.isChangingConfigurations()) {
                oVar.e().a();
            }
            oVar.f1290s.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle v(o oVar) {
        Bundle bundle = new Bundle();
        oVar.f1294w.e(bundle);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(o oVar, Context context) {
        v3.n.e(context, "it");
        Bundle bundleA = oVar.a().a("android:support:activity-result");
        if (bundleA != null) {
            oVar.f1294w.d(bundleA);
        }
    }

    private final void y(final g0 g0Var) {
        f().a(new androidx.lifecycle.m() { // from class: b.e
            @Override // androidx.lifecycle.m
            public final void n(androidx.lifecycle.o oVar, k.a aVar) {
                o.z(g0Var, this, oVar, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(g0 g0Var, o oVar, androidx.lifecycle.o oVar2, k.a aVar) {
        v3.n.e(oVar2, "<unused var>");
        v3.n.e(aVar, "event");
        if (aVar == k.a.ON_CREATE) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = oVar.getOnBackInvokedDispatcher();
            v3.n.d(onBackInvokedDispatcher, "getOnBackInvokedDispatcher(...)");
            g0Var.f(onBackInvokedDispatcher);
        }
    }

    public final void A(d.b bVar) {
        v3.n.e(bVar, "listener");
        this.f1286o.a(bVar);
    }

    public d0 G() {
        return (d0) this.f1291t.getValue();
    }

    public y2.c H() {
        return I().e();
    }

    public final g0 I() {
        return (g0) this.H.getValue();
    }

    public void K() {
        View decorView = getWindow().getDecorView();
        v3.n.d(decorView, "getDecorView(...)");
        o0.b(decorView, this);
        View decorView2 = getWindow().getDecorView();
        v3.n.d(decorView2, "getDecorView(...)");
        p0.b(decorView2, this);
        View decorView3 = getWindow().getDecorView();
        v3.n.d(decorView3, "getDecorView(...)");
        a3.m.b(decorView3, this);
        View decorView4 = getWindow().getDecorView();
        v3.n.d(decorView4, "getDecorView(...)");
        m0.a(decorView4, this);
        View decorView5 = getWindow().getDecorView();
        v3.n.d(decorView5, "getDecorView(...)");
        l0.a(decorView5, this);
        View decorView6 = getWindow().getDecorView();
        v3.n.d(decorView6, "getDecorView(...)");
        y2.y.a(decorView6, this);
    }

    public void L() {
        invalidateOptionsMenu();
    }

    public Object R() {
        return null;
    }

    @Override // a3.i
    public final a3.f a() {
        return this.f1288q.a();
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        K();
        d dVar = this.f1290s;
        View decorView = getWindow().getDecorView();
        v3.n.d(decorView, "getDecorView(...)");
        dVar.g(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // androidx.lifecycle.i
    public l0.c c() {
        return (l0.c) this.G.getValue();
    }

    @Override // androidx.lifecycle.i
    public w2.a d() {
        w2.b bVar = new w2.b(null, 1, null);
        if (getApplication() != null) {
            bVar.c(l0.a.f1136h, getApplication());
        }
        bVar.c(androidx.lifecycle.d0.f1096a, this);
        bVar.c(androidx.lifecycle.d0.f1097b, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            bVar.c(androidx.lifecycle.d0.f1098c, extras);
        }
        return bVar;
    }

    @Override // androidx.lifecycle.n0
    public androidx.lifecycle.m0 e() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        D();
        androidx.lifecycle.m0 m0Var = this.f1289r;
        v3.n.b(m0Var);
        return m0Var;
    }

    @Override // c2.a, androidx.lifecycle.o
    public androidx.lifecycle.k f() {
        return super.f();
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i5, int i6, Intent intent) {
        if (this.f1294w.b(i5, i6, intent)) {
            return;
        }
        super.onActivityResult(i5, i6, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        J().m();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        v3.n.e(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Iterator it = this.f1295x.iterator();
        v3.n.d(it, "iterator(...)");
        while (it.hasNext()) {
            ((j2.a) it.next()).accept(configuration);
        }
    }

    @Override // c2.a, android.app.Activity
    protected void onCreate(Bundle bundle) {
        this.f1288q.c(bundle);
        this.f1286o.c(this);
        super.onCreate(bundle);
        androidx.lifecycle.y.f1175n.c(this);
        int i5 = this.f1292u;
        if (i5 != 0) {
            setContentView(i5);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i5, Menu menu) {
        v3.n.e(menu, "menu");
        if (i5 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i5, menu);
        this.f1287p.a(menu, getMenuInflater());
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i5, MenuItem menuItem) {
        v3.n.e(menuItem, "item");
        if (super.onMenuItemSelected(i5, menuItem)) {
            return true;
        }
        if (i5 == 0) {
            return this.f1287p.c(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z4) {
        if (this.D) {
            return;
        }
        Iterator it = this.A.iterator();
        v3.n.d(it, "iterator(...)");
        while (it.hasNext()) {
            ((j2.a) it.next()).accept(new c2.b(z4));
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        v3.n.e(intent, "intent");
        super.onNewIntent(intent);
        Iterator it = this.f1297z.iterator();
        v3.n.d(it, "iterator(...)");
        while (it.hasNext()) {
            ((j2.a) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i5, Menu menu) {
        v3.n.e(menu, "menu");
        this.f1287p.b(menu);
        super.onPanelClosed(i5, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z4) {
        if (this.E) {
            return;
        }
        Iterator it = this.B.iterator();
        v3.n.d(it, "iterator(...)");
        while (it.hasNext()) {
            ((j2.a) it.next()).accept(new c2.c(z4));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i5, View view, Menu menu) {
        v3.n.e(menu, "menu");
        if (i5 != 0) {
            return true;
        }
        super.onPreparePanel(i5, view, menu);
        this.f1287p.d(menu);
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i5, String[] strArr, int[] iArr) {
        v3.n.e(strArr, "permissions");
        v3.n.e(iArr, "grantResults");
        if (this.f1294w.b(i5, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i5, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        c cVar;
        Object objR = R();
        androidx.lifecycle.m0 m0VarA = this.f1289r;
        if (m0VarA == null && (cVar = (c) getLastNonConfigurationInstance()) != null) {
            m0VarA = cVar.a();
        }
        if (m0VarA == null && objR == null) {
            return null;
        }
        c cVar2 = new c();
        cVar2.b(objR);
        cVar2.c(m0VarA);
        return cVar2;
    }

    @Override // c2.a, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        v3.n.e(bundle, "outState");
        if (f() instanceof androidx.lifecycle.p) {
            androidx.lifecycle.k kVarF = f();
            v3.n.c(kVarF, "null cannot be cast to non-null type androidx.lifecycle.LifecycleRegistry");
            ((androidx.lifecycle.p) kVarF).m(k.b.f1123o);
        }
        super.onSaveInstanceState(bundle);
        this.f1288q.d(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i5) {
        super.onTrimMemory(i5);
        Iterator it = this.f1296y.iterator();
        v3.n.d(it, "iterator(...)");
        while (it.hasNext()) {
            ((j2.a) it.next()).accept(Integer.valueOf(i5));
        }
    }

    @Override // android.app.Activity
    protected void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.C.iterator();
        v3.n.d(it, "iterator(...)");
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (e3.a.d()) {
                e3.a.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            G().b();
            e3.a.b();
        } catch (Throwable th) {
            e3.a.b();
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i5) {
        K();
        d dVar = this.f1290s;
        View decorView = getWindow().getDecorView();
        v3.n.d(decorView, "getDecorView(...)");
        dVar.g(decorView);
        super.setContentView(i5);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i5) {
        v3.n.e(intent, "intent");
        super.startActivityForResult(intent, i5);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i5, Intent intent, int i6, int i7, int i8) throws IntentSender.SendIntentException {
        v3.n.e(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i5, intent, i6, i7, i8);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i5, Bundle bundle) {
        v3.n.e(intent, "intent");
        super.startActivityForResult(intent, i5, bundle);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i5, Intent intent, int i6, int i7, int i8, Bundle bundle) throws IntentSender.SendIntentException {
        v3.n.e(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i5, intent, i6, i7, i8, bundle);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z4, Configuration configuration) {
        v3.n.e(configuration, "newConfig");
        this.D = true;
        try {
            super.onMultiWindowModeChanged(z4, configuration);
            this.D = false;
            Iterator it = this.A.iterator();
            v3.n.d(it, "iterator(...)");
            while (it.hasNext()) {
                ((j2.a) it.next()).accept(new c2.b(z4, configuration));
            }
        } catch (Throwable th) {
            this.D = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z4, Configuration configuration) {
        v3.n.e(configuration, "newConfig");
        this.E = true;
        try {
            super.onPictureInPictureModeChanged(z4, configuration);
            this.E = false;
            Iterator it = this.B.iterator();
            v3.n.d(it, "iterator(...)");
            while (it.hasNext()) {
                ((j2.a) it.next()).accept(new c2.c(z4, configuration));
            }
        } catch (Throwable th) {
            this.E = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        K();
        d dVar = this.f1290s;
        View decorView = getWindow().getDecorView();
        v3.n.d(decorView, "getDecorView(...)");
        dVar.g(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        K();
        d dVar = this.f1290s;
        View decorView = getWindow().getDecorView();
        v3.n.d(decorView, "getDecorView(...)");
        dVar.g(decorView);
        super.setContentView(view, layoutParams);
    }
}
