package n2;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import k2.c0;
import k2.k;
import k2.o;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
class g {

    /* renamed from: a, reason: collision with root package name */
    private final View f3777a;

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList f3778b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private e2.e f3779c;

    /* renamed from: d, reason: collision with root package name */
    private e2.e f3780d;

    /* renamed from: e, reason: collision with root package name */
    private int f3781e;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    class a extends View {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ ViewGroup f3782m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, ViewGroup viewGroup) {
            super(context);
            this.f3782m = viewGroup;
        }

        @Override // android.view.View
        protected void onConfigurationChanged(Configuration configuration) {
            Drawable background = this.f3782m.getBackground();
            int color = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
            if (g.this.f3781e != color) {
                g.this.f3781e = color;
                for (int size = g.this.f3778b.size() - 1; size >= 0; size--) {
                    ((c) g.this.f3778b.get(size)).d(color);
                }
            }
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    class b extends o.b {

        /* renamed from: o, reason: collision with root package name */
        private final HashMap f3784o;

        b(int i5) {
            super(i5);
            this.f3784o = new HashMap();
        }

        private boolean g(o oVar) {
            return (oVar.d() & c0.p.h()) != 0;
        }

        @Override // k2.o.b
        public void c(o oVar) {
            if (g(oVar)) {
                this.f3784o.remove(oVar);
                for (int size = g.this.f3778b.size() - 1; size >= 0; size--) {
                    ((c) g.this.f3778b.get(size)).a();
                }
            }
        }

        @Override // k2.o.b
        public void d(o oVar) {
            if (g(oVar)) {
                for (int size = g.this.f3778b.size() - 1; size >= 0; size--) {
                    ((c) g.this.f3778b.get(size)).e();
                }
            }
        }

        @Override // k2.o.b
        public c0 e(c0 c0Var, List list) {
            RectF rectF = new RectF(1.0f, 1.0f, 1.0f, 1.0f);
            int i5 = 0;
            for (int size = list.size() - 1; size >= 0; size--) {
                o oVar = (o) list.get(size);
                Integer num = (Integer) this.f3784o.get(oVar);
                if (num != null) {
                    int iIntValue = num.intValue();
                    float fA = oVar.a();
                    if ((iIntValue & 1) != 0) {
                        rectF.left = fA;
                    }
                    if ((iIntValue & 2) != 0) {
                        rectF.top = fA;
                    }
                    if ((iIntValue & 4) != 0) {
                        rectF.right = fA;
                    }
                    if ((iIntValue & 8) != 0) {
                        rectF.bottom = fA;
                    }
                    i5 |= iIntValue;
                }
            }
            e2.e eVarI = g.this.i(c0Var);
            for (int size2 = g.this.f3778b.size() - 1; size2 >= 0; size2--) {
                ((c) g.this.f3778b.get(size2)).b(i5, eVarI, rectF);
            }
            return c0Var;
        }

        @Override // k2.o.b
        public o.a f(o oVar, o.a aVar) {
            if (!g(oVar)) {
                return aVar;
            }
            e2.e eVarB = aVar.b();
            e2.e eVarA = aVar.a();
            int i5 = eVarB.f1917a != eVarA.f1917a ? 1 : 0;
            if (eVarB.f1918b != eVarA.f1918b) {
                i5 |= 2;
            }
            if (eVarB.f1919c != eVarA.f1919c) {
                i5 |= 4;
            }
            if (eVarB.f1920d != eVarA.f1920d) {
                i5 |= 8;
            }
            this.f3784o.put(oVar, Integer.valueOf(i5));
            return aVar;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    interface c {
        void a();

        void b(int i5, e2.e eVar, RectF rectF);

        void c(e2.e eVar, e2.e eVar2);

        void d(int i5);

        void e();
    }

    g(ViewGroup viewGroup) {
        e2.e eVar = e2.e.f1916e;
        this.f3779c = eVar;
        this.f3780d = eVar;
        Drawable background = viewGroup.getBackground();
        this.f3781e = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        a aVar = new a(viewGroup.getContext(), viewGroup);
        this.f3777a = aVar;
        aVar.setWillNotDraw(true);
        k.q(aVar, new k2.f() { // from class: n2.e
            @Override // k2.f
            public final c0 a(View view, c0 c0Var) {
                return g.b(this.f3775m, view, c0Var);
            }
        });
        k.r(aVar, new b(0));
        viewGroup.addView(aVar, 0);
    }

    public static /* synthetic */ void a(g gVar) {
        ViewParent parent = gVar.f3777a.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(gVar.f3777a);
        }
    }

    public static /* synthetic */ c0 b(g gVar, View view, c0 c0Var) {
        e2.e eVarI = gVar.i(c0Var);
        e2.e eVarJ = gVar.j(c0Var);
        if (!eVarI.equals(gVar.f3779c) || !eVarJ.equals(gVar.f3780d)) {
            gVar.f3779c = eVarI;
            gVar.f3780d = eVarJ;
            for (int size = gVar.f3778b.size() - 1; size >= 0; size--) {
                ((c) gVar.f3778b.get(size)).c(eVarI, eVarJ);
            }
        }
        return c0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e2.e i(c0 c0Var) {
        return e2.e.b(c0Var.f(c0.p.h()), c0Var.f(c0.p.j()));
    }

    private e2.e j(c0 c0Var) {
        return e2.e.b(c0Var.g(c0.p.h()), c0Var.g(c0.p.j()));
    }

    void g(c cVar) {
        if (this.f3778b.contains(cVar)) {
            return;
        }
        this.f3778b.add(cVar);
        cVar.c(this.f3779c, this.f3780d);
        cVar.d(this.f3781e);
    }

    void h() {
        this.f3777a.post(new Runnable() { // from class: n2.f
            @Override // java.lang.Runnable
            public final void run() {
                g.a(this.f3776m);
            }
        });
    }

    boolean k() {
        return !this.f3778b.isEmpty();
    }

    void l(c cVar) {
        this.f3778b.remove(cVar);
    }
}
