package l2;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class w {

    /* renamed from: a, reason: collision with root package name */
    private final Object f3430a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static class a extends AccessibilityNodeProvider {

        /* renamed from: a, reason: collision with root package name */
        final w f3431a;

        a(w wVar) {
            this.f3431a = wVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i5) {
            v vVarB = this.f3431a.b(i5);
            if (vVarB == null) {
                return null;
            }
            return vVarB.T0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List findAccessibilityNodeInfosByText(String str, int i5) {
            List listC = this.f3431a.c(str, i5);
            if (listC == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = listC.size();
            for (int i6 = 0; i6 < size; i6++) {
                arrayList.add(((v) listC.get(i6)).T0());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i5) {
            v vVarD = this.f3431a.d(i5);
            if (vVarD == null) {
                return null;
            }
            return vVarD.T0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i5, int i6, Bundle bundle) {
            return this.f3431a.f(i5, i6, bundle);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static class b extends a {
        b(w wVar) {
            super(wVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i5, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f3431a.a(i5, v.U0(accessibilityNodeInfo), str, bundle);
        }
    }

    public w() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3430a = new b(this);
        } else {
            this.f3430a = new a(this);
        }
    }

    public v b(int i5) {
        return null;
    }

    public List c(String str, int i5) {
        return null;
    }

    public v d(int i5) {
        return null;
    }

    public Object e() {
        return this.f3430a;
    }

    public boolean f(int i5, int i6, Bundle bundle) {
        return false;
    }

    public w(Object obj) {
        this.f3430a = obj;
    }

    public void a(int i5, v vVar, String str, Bundle bundle) {
    }
}
