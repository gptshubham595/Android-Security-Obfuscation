package b;

import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.d0;
import androidx.lifecycle.g0;
import androidx.lifecycle.l0;
import androidx.lifecycle.m0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import b1.d1;
import com.example.sample.MainActivity;
import com.example.sample.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class j extends a2.a implements u0, androidx.lifecycle.k, v2.e {

    /* renamed from: e, reason: collision with root package name */
    public final d.a f267e;

    /* renamed from: f, reason: collision with root package name */
    public final a1.d f268f;

    /* renamed from: g, reason: collision with root package name */
    public final d1 f269g;

    /* renamed from: h, reason: collision with root package name */
    public t0 f270h;

    /* renamed from: i, reason: collision with root package name */
    public final h f271i;

    /* renamed from: j, reason: collision with root package name */
    public final d3.l f272j;

    /* renamed from: k, reason: collision with root package name */
    public final i f273k;

    /* renamed from: l, reason: collision with root package name */
    public final CopyOnWriteArrayList f274l;

    /* renamed from: m, reason: collision with root package name */
    public final CopyOnWriteArrayList f275m;

    /* renamed from: n, reason: collision with root package name */
    public final CopyOnWriteArrayList f276n;

    /* renamed from: o, reason: collision with root package name */
    public final CopyOnWriteArrayList f277o;

    /* renamed from: p, reason: collision with root package name */
    public final CopyOnWriteArrayList f278p;

    /* renamed from: q, reason: collision with root package name */
    public final CopyOnWriteArrayList f279q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f280r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f281s;

    /* renamed from: t, reason: collision with root package name */
    public final d3.l f282t;

    /* renamed from: u, reason: collision with root package name */
    public final d3.l f283u;

    public j() {
        v2.d dVar;
        d.a aVar = new d.a();
        this.f267e = aVar;
        MainActivity mainActivity = (MainActivity) this;
        this.f268f = new a1.d(6);
        x2.a aVar2 = new x2.a(mainActivity, new l0(mainActivity, 6));
        d1 d1Var = new d1(aVar2, 14);
        this.f269g = d1Var;
        this.f271i = new h(mainActivity);
        this.f272j = a.a.x(new l0(mainActivity, 2));
        new AtomicInteger();
        this.f273k = new i();
        this.f274l = new CopyOnWriteArrayList();
        this.f275m = new CopyOnWriteArrayList();
        this.f276n = new CopyOnWriteArrayList();
        this.f277o = new CopyOnWriteArrayList();
        this.f278p = new CopyOnWriteArrayList();
        this.f279q = new CopyOnWriteArrayList();
        this.f282t = a.a.x(new l0(mainActivity, 3));
        androidx.lifecycle.w wVar = this.f38d;
        if (wVar == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        wVar.a(new d(0, mainActivity));
        int i4 = 1;
        this.f38d.a(new d(i4, mainActivity));
        this.f38d.a(new v2.b(mainActivity, i4));
        aVar2.a();
        androidx.lifecycle.p pVar = this.f38d.f234c;
        if (pVar != androidx.lifecycle.p.f217e && pVar != androidx.lifecycle.p.f218f) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        x2.a aVar3 = (x2.a) ((d1) d1Var.f335f).f334e;
        synchronized (aVar3.f3754c) {
            Iterator it = aVar3.f3755d.entrySet().iterator();
            do {
                dVar = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                v2.d dVar2 = (v2.d) entry.getValue();
                if (p3.g.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                    dVar = dVar2;
                }
            } while (dVar == null);
        }
        if (dVar == null) {
            m0 m0Var = new m0((d1) d1Var.f335f, mainActivity);
            ((d1) d1Var.f335f).l("androidx.lifecycle.internal.SavedStateHandlesProvider", m0Var);
            this.f38d.a(new androidx.lifecycle.e(1, m0Var));
        }
        ((d1) d1Var.f335f).l("android:support:activity-result", new e(0, mainActivity));
        f fVar = new f(mainActivity);
        j jVar = aVar.f1003b;
        if (jVar != null) {
            fVar.a(jVar);
        }
        aVar.f1002a.add(fVar);
        a.a.x(new l0(mainActivity, 4));
        this.f283u = a.a.x(new l0(mainActivity, 5));
    }

    public static void b(MainActivity mainActivity) {
        try {
            super.onBackPressed();
        } catch (IllegalStateException e4) {
            if (!p3.g.a(e4.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                throw e4;
            }
        } catch (NullPointerException e5) {
            if (!p3.g.a(e5.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                throw e5;
            }
        }
    }

    @Override // androidx.lifecycle.u
    public final androidx.lifecycle.w a() {
        return this.f38d;
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        d();
        View decorView = getWindow().getDecorView();
        p3.g.d(decorView, "getDecorView(...)");
        this.f271i.a(decorView);
        super.addContentView(view, layoutParams);
    }

    public final t0 c() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        if (this.f270h == null) {
            g gVar = (g) getLastNonConfigurationInstance();
            if (gVar != null) {
                this.f270h = gVar.f256a;
            }
            if (this.f270h == null) {
                this.f270h = new t0(0);
            }
        }
        t0 t0Var = this.f270h;
        p3.g.b(t0Var);
        return t0Var;
    }

    public final void d() {
        View decorView = getWindow().getDecorView();
        p3.g.d(decorView, "getDecorView(...)");
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        p3.g.d(decorView2, "getDecorView(...)");
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        p3.g.d(decorView3, "getDecorView(...)");
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        p3.g.d(decorView4, "getDecorView(...)");
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        p3.g.d(decorView5, "getDecorView(...)");
        decorView5.setTag(R.id.report_drawn, this);
        View decorView6 = getWindow().getDecorView();
        p3.g.d(decorView6, "getDecorView(...)");
        decorView6.setTag(R.id.view_tree_navigation_event_dispatcher_owner, this);
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i4, int i5, Intent intent) {
        if (this.f273k.a(i4, i5, intent)) {
            return;
        }
        super.onActivityResult(i4, i5, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        ((t2.a) this.f282t.getValue()).a();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        p3.g.e(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Iterator it = this.f274l.iterator();
        p3.g.d(it, "iterator(...)");
        while (it.hasNext()) {
            ((g2.a) it.next()).accept(configuration);
        }
    }

    @Override // a2.a, android.app.Activity
    public void onCreate(Bundle bundle) {
        x2.a aVar = (x2.a) this.f269g.f334e;
        MainActivity mainActivity = aVar.f3752a;
        if (!aVar.f3756e) {
            aVar.a();
        }
        if (mainActivity.f38d.f234c.compareTo(androidx.lifecycle.p.f219g) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + mainActivity.f38d.f234c).toString());
        }
        if (aVar.f3758g) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        Bundle bundleP = null;
        if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
            bundleP = o.d.p(bundle, "androidx.lifecycle.BundlableSavedStateRegistry.key");
        }
        aVar.f3757f = bundleP;
        aVar.f3758g = true;
        d.a aVar2 = this.f267e;
        aVar2.getClass();
        aVar2.f1003b = this;
        Iterator it = aVar2.f1002a.iterator();
        while (it.hasNext()) {
            ((f) it.next()).a(this);
        }
        super.onCreate(bundle);
        int i4 = g0.f190e;
        d0.b(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i4, Menu menu) {
        p3.g.e(menu, "menu");
        if (i4 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i4, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.f268f.f37e).iterator();
        if (!it.hasNext()) {
            return true;
        }
        it.next().getClass();
        throw new ClassCastException();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i4, MenuItem menuItem) {
        p3.g.e(menuItem, "item");
        if (super.onMenuItemSelected(i4, menuItem)) {
            return true;
        }
        if (i4 != 0) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) this.f268f.f37e).iterator();
        if (!it.hasNext()) {
            return false;
        }
        it.next().getClass();
        throw new ClassCastException();
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z4) {
        if (this.f280r) {
            return;
        }
        Iterator it = this.f277o.iterator();
        p3.g.d(it, "iterator(...)");
        while (it.hasNext()) {
            ((g2.a) it.next()).accept(new a2.b(0));
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        p3.g.e(intent, "intent");
        super.onNewIntent(intent);
        Iterator it = this.f276n.iterator();
        p3.g.d(it, "iterator(...)");
        while (it.hasNext()) {
            ((g2.a) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i4, Menu menu) {
        p3.g.e(menu, "menu");
        Iterator it = ((CopyOnWriteArrayList) this.f268f.f37e).iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        super.onPanelClosed(i4, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z4) {
        if (this.f281s) {
            return;
        }
        Iterator it = this.f278p.iterator();
        p3.g.d(it, "iterator(...)");
        while (it.hasNext()) {
            ((g2.a) it.next()).accept(new a2.b(1));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i4, View view, Menu menu) {
        p3.g.e(menu, "menu");
        if (i4 != 0) {
            return true;
        }
        super.onPreparePanel(i4, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.f268f.f37e).iterator();
        if (!it.hasNext()) {
            return true;
        }
        it.next().getClass();
        throw new ClassCastException();
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i4, String[] strArr, int[] iArr) {
        p3.g.e(strArr, "permissions");
        p3.g.e(iArr, "grantResults");
        if (this.f273k.a(i4, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i4, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        g gVar;
        t0 t0Var = this.f270h;
        if (t0Var == null && (gVar = (g) getLastNonConfigurationInstance()) != null) {
            t0Var = gVar.f256a;
        }
        if (t0Var == null) {
            return null;
        }
        g gVar2 = new g();
        gVar2.f256a = t0Var;
        return gVar2;
    }

    @Override // a2.a, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        p3.g.e(bundle, "outState");
        androidx.lifecycle.w wVar = this.f38d;
        if (wVar != null) {
            p3.g.c(wVar, "null cannot be cast to non-null type androidx.lifecycle.LifecycleRegistry");
            androidx.lifecycle.p pVar = androidx.lifecycle.p.f218f;
            wVar.c("setCurrentState");
            wVar.e(pVar);
        }
        super.onSaveInstanceState(bundle);
        d1 d1Var = this.f269g;
        d1Var.getClass();
        x2.a aVar = (x2.a) d1Var.f334e;
        Bundle bundleJ = r3.a.j((d3.h[]) Arrays.copyOf(new d3.h[0], 0));
        Bundle bundle2 = aVar.f3757f;
        if (bundle2 != null) {
            bundleJ.putAll(bundle2);
        }
        synchronized (aVar.f3754c) {
            for (Map.Entry entry : aVar.f3755d.entrySet()) {
                String str = (String) entry.getKey();
                Bundle bundleA = ((v2.d) entry.getValue()).a();
                p3.g.e(str, "key");
                bundleJ.putBundle(str, bundleA);
            }
        }
        if (bundleJ.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundleJ);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i4) {
        super.onTrimMemory(i4);
        Iterator it = this.f275m.iterator();
        p3.g.d(it, "iterator(...)");
        while (it.hasNext()) {
            ((g2.a) it.next()).accept(Integer.valueOf(i4));
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.f279q.iterator();
        p3.g.d(it, "iterator(...)");
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (o1.b.n()) {
                o1.b.f("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            s sVar = (s) this.f272j.getValue();
            synchronized (sVar.f287a) {
                try {
                    sVar.f288b = true;
                    ArrayList arrayList = sVar.f289c;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        ((o3.a) obj).a();
                    }
                    sVar.f289c.clear();
                } finally {
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i4) {
        d();
        View decorView = getWindow().getDecorView();
        p3.g.d(decorView, "getDecorView(...)");
        this.f271i.a(decorView);
        super.setContentView(i4);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i4) {
        p3.g.e(intent, "intent");
        super.startActivityForResult(intent, i4);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i4, Intent intent, int i5, int i6, int i7) throws IntentSender.SendIntentException {
        p3.g.e(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i4, intent, i5, i6, i7);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i4, Bundle bundle) {
        p3.g.e(intent, "intent");
        super.startActivityForResult(intent, i4, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i4, Intent intent, int i5, int i6, int i7, Bundle bundle) throws IntentSender.SendIntentException {
        p3.g.e(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i4, intent, i5, i6, i7, bundle);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        d();
        View decorView = getWindow().getDecorView();
        p3.g.d(decorView, "getDecorView(...)");
        this.f271i.a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z4, Configuration configuration) {
        p3.g.e(configuration, "newConfig");
        this.f280r = true;
        try {
            super.onMultiWindowModeChanged(z4, configuration);
            this.f280r = false;
            Iterator it = this.f277o.iterator();
            p3.g.d(it, "iterator(...)");
            while (it.hasNext()) {
                ((g2.a) it.next()).accept(new a2.b(0));
            }
        } catch (Throwable th) {
            this.f280r = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z4, Configuration configuration) {
        p3.g.e(configuration, "newConfig");
        this.f281s = true;
        try {
            super.onPictureInPictureModeChanged(z4, configuration);
            this.f281s = false;
            Iterator it = this.f278p.iterator();
            p3.g.d(it, "iterator(...)");
            while (it.hasNext()) {
                ((g2.a) it.next()).accept(new a2.b(1));
            }
        } catch (Throwable th) {
            this.f281s = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        d();
        View decorView = getWindow().getDecorView();
        p3.g.d(decorView, "getDecorView(...)");
        this.f271i.a(decorView);
        super.setContentView(view, layoutParams);
    }
}
