package androidx.compose.ui.platform;

import a3.f;
import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import v.k4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class u1 {

    /* renamed from: a, reason: collision with root package name */
    private static final Class[] f850a = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.a {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ boolean f851n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ a3.f f852o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ String f853p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z4, a3.f fVar, String str) {
            super(0);
            this.f851n = z4;
            this.f852o = fVar;
            this.f853p = str;
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            c();
            return i3.x.f2830a;
        }

        public final void c() {
            if (this.f851n) {
                this.f852o.e(this.f853p);
            }
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        public static final b f854n = new b();

        b() {
            super(1);
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean i(Object obj) {
            return Boolean.valueOf(u1.f(obj));
        }
    }

    public static final s1 b(View view, a3.i iVar) {
        Object parent = view.getParent();
        v3.n.c(parent, "null cannot be cast to non-null type android.view.View");
        View view2 = (View) parent;
        Object tag = view2.getTag(i0.n.H);
        String strValueOf = tag instanceof String ? (String) tag : null;
        if (strValueOf == null) {
            strValueOf = String.valueOf(view2.getId());
        }
        return c(strValueOf, iVar);
    }

    public static final s1 c(String str, a3.i iVar) {
        boolean z4;
        String str2 = e0.b.class.getSimpleName() + ':' + str;
        a3.f fVarA = iVar.a();
        Bundle bundleA = fVarA.a(str2);
        final e0.b bVarC = e0.e.c(bundleA != null ? h(bundleA) : null, b.f854n);
        try {
            fVarA.c(str2, new f.b() { // from class: androidx.compose.ui.platform.t1
                @Override // a3.f.b
                public final Bundle a() {
                    return u1.d(bVarC);
                }
            });
            z4 = true;
        } catch (IllegalArgumentException unused) {
            z4 = false;
        }
        return new s1(bVarC, new a(z4, fVarA, str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle d(e0.b bVar) {
        return g(bVar.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(Object obj) {
        if (obj instanceof f0.w) {
            f0.w wVar = (f0.w) obj;
            if (wVar.a() != k4.f() && wVar.a() != k4.i() && wVar.a() != k4.g()) {
                return false;
            }
            Object value = wVar.getValue();
            if (value == null) {
                return true;
            }
            return f(value);
        }
        if ((obj instanceof i3.e) && (obj instanceof Serializable)) {
            return false;
        }
        for (Class cls : f850a) {
            if (cls.isInstance(obj)) {
                return true;
            }
        }
        return false;
    }

    private static final Bundle g(Map map) {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            bundle.putParcelableArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
        }
        return bundle;
    }

    private static final Map h(Bundle bundle) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : bundle.keySet()) {
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(str);
            v3.n.c(parcelableArrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>");
            linkedHashMap.put(str, parcelableArrayList);
        }
        return linkedHashMap;
    }
}
