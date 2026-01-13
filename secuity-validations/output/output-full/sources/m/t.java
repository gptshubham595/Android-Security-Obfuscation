package m;

import android.view.View;
import com.example.sample.R;
import h2.q0;
import i.g0;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class t {

    /* renamed from: u, reason: collision with root package name */
    public static final WeakHashMap f2107u = new WeakHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final a f2108a = a2.b.b("captionBar", 4);

    /* renamed from: b, reason: collision with root package name */
    public final a f2109b;

    /* renamed from: c, reason: collision with root package name */
    public final a f2110c;

    /* renamed from: d, reason: collision with root package name */
    public final a f2111d;

    /* renamed from: e, reason: collision with root package name */
    public final a f2112e;

    /* renamed from: f, reason: collision with root package name */
    public final a f2113f;

    /* renamed from: g, reason: collision with root package name */
    public final a f2114g;

    /* renamed from: h, reason: collision with root package name */
    public final a f2115h;

    /* renamed from: i, reason: collision with root package name */
    public final a f2116i;

    /* renamed from: j, reason: collision with root package name */
    public final r f2117j;

    /* renamed from: k, reason: collision with root package name */
    public final r f2118k;

    /* renamed from: l, reason: collision with root package name */
    public final r f2119l;

    /* renamed from: m, reason: collision with root package name */
    public final r f2120m;

    /* renamed from: n, reason: collision with root package name */
    public final r f2121n;

    /* renamed from: o, reason: collision with root package name */
    public final r f2122o;

    /* renamed from: p, reason: collision with root package name */
    public final r f2123p;

    /* renamed from: q, reason: collision with root package name */
    public final r f2124q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f2125r;

    /* renamed from: s, reason: collision with root package name */
    public int f2126s;

    /* renamed from: t, reason: collision with root package name */
    public final m f2127t;

    public t(View view) {
        a aVarB = a2.b.b("displayCutout", 128);
        this.f2109b = aVarB;
        a aVarB2 = a2.b.b("ime", 8);
        this.f2110c = aVarB2;
        a aVarB3 = a2.b.b("mandatorySystemGestures", 32);
        this.f2111d = aVarB3;
        this.f2112e = a2.b.b("navigationBars", 2);
        this.f2113f = a2.b.b("statusBars", 1);
        a aVarB4 = a2.b.b("systemBars", 519);
        this.f2114g = aVarB4;
        a aVarB5 = a2.b.b("systemGestures", 16);
        this.f2115h = aVarB5;
        a aVarB6 = a2.b.b("tappableElement", 64);
        this.f2116i = aVarB6;
        r rVar = new r(new n(0, 0, 0, 0), "waterfall");
        this.f2117j = rVar;
        new q(new q(aVarB4, aVarB2), aVarB);
        new q(new q(new q(aVarB6, aVarB3), aVarB5), rVar);
        this.f2118k = a2.b.c("captionBarIgnoringVisibility", 4);
        this.f2119l = a2.b.c("navigationBarsIgnoringVisibility", 2);
        this.f2120m = a2.b.c("statusBarsIgnoringVisibility", 1);
        this.f2121n = a2.b.c("systemBarsIgnoringVisibility", 519);
        this.f2122o = a2.b.c("tappableElementIgnoringVisibility", 64);
        this.f2123p = a2.b.c("imeAnimationTarget", 8);
        this.f2124q = a2.b.c("imeAnimationSource", 8);
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(R.id.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.f2125r = bool != null ? bool.booleanValue() : true;
        this.f2127t = new m(this);
    }

    public static void a(t tVar, q0 q0Var) {
        boolean z4 = false;
        tVar.f2108a.f(q0Var, 0);
        tVar.f2110c.f(q0Var, 0);
        tVar.f2109b.f(q0Var, 0);
        tVar.f2112e.f(q0Var, 0);
        tVar.f2113f.f(q0Var, 0);
        tVar.f2114g.f(q0Var, 0);
        tVar.f2115h.f(q0Var, 0);
        tVar.f2116i.f(q0Var, 0);
        tVar.f2111d.f(q0Var, 0);
        tVar.f2118k.f(a.a.J(q0Var.f1419a.g(4)));
        tVar.f2119l.f(a.a.J(q0Var.f1419a.g(2)));
        tVar.f2120m.f(a.a.J(q0Var.f1419a.g(1)));
        tVar.f2121n.f(a.a.J(q0Var.f1419a.g(519)));
        tVar.f2122o.f(a.a.J(q0Var.f1419a.g(64)));
        h2.c cVarE = q0Var.f1419a.e();
        if (cVarE != null) {
            tVar.f2117j.f(a.a.J(cVarE.a()));
        }
        synchronized (f0.p.f1209c) {
            g0 g0Var = f0.p.f1216j.f1151h;
            if (g0Var != null) {
                if (g0Var.h()) {
                    z4 = true;
                }
            }
        }
        if (z4) {
            f0.p.a();
        }
    }
}
