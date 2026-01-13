package l2;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import l2.x;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class v {

    /* renamed from: d, reason: collision with root package name */
    private static int f3397d;

    /* renamed from: a, reason: collision with root package name */
    private final AccessibilityNodeInfo f3398a;

    /* renamed from: b, reason: collision with root package name */
    public int f3399b = -1;

    /* renamed from: c, reason: collision with root package name */
    private int f3400c = -1;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static class a {
        public static final a A;
        public static final a B;
        public static final a C;
        public static final a D;
        public static final a E;
        public static final a F;
        public static final a G;
        public static final a H;
        public static final a I;
        public static final a J;
        public static final a K;
        public static final a L;
        public static final a M;
        public static final a N;
        public static final a O;
        public static final a P;
        public static final a Q;
        public static final a R;
        public static final a S;
        public static final a T;
        public static final a U;

        /* renamed from: d, reason: collision with root package name */
        public static final a f3401d = new a(1, null);

        /* renamed from: e, reason: collision with root package name */
        public static final a f3402e = new a(2, null);

        /* renamed from: f, reason: collision with root package name */
        public static final a f3403f = new a(4, null);

        /* renamed from: g, reason: collision with root package name */
        public static final a f3404g = new a(8, null);

        /* renamed from: h, reason: collision with root package name */
        public static final a f3405h = new a(16, null);

        /* renamed from: i, reason: collision with root package name */
        public static final a f3406i = new a(32, null);

        /* renamed from: j, reason: collision with root package name */
        public static final a f3407j = new a(64, null);

        /* renamed from: k, reason: collision with root package name */
        public static final a f3408k = new a(128, null);

        /* renamed from: l, reason: collision with root package name */
        public static final a f3409l = new a(256, null, x.b.class);

        /* renamed from: m, reason: collision with root package name */
        public static final a f3410m = new a(512, null, x.b.class);

        /* renamed from: n, reason: collision with root package name */
        public static final a f3411n = new a(1024, null, x.c.class);

        /* renamed from: o, reason: collision with root package name */
        public static final a f3412o = new a(2048, null, x.c.class);

        /* renamed from: p, reason: collision with root package name */
        public static final a f3413p = new a(4096, null);

        /* renamed from: q, reason: collision with root package name */
        public static final a f3414q = new a(8192, null);

        /* renamed from: r, reason: collision with root package name */
        public static final a f3415r = new a(16384, null);

        /* renamed from: s, reason: collision with root package name */
        public static final a f3416s = new a(32768, null);

        /* renamed from: t, reason: collision with root package name */
        public static final a f3417t = new a(65536, null);

        /* renamed from: u, reason: collision with root package name */
        public static final a f3418u = new a(131072, null, x.g.class);

        /* renamed from: v, reason: collision with root package name */
        public static final a f3419v = new a(262144, null);

        /* renamed from: w, reason: collision with root package name */
        public static final a f3420w = new a(524288, null);

        /* renamed from: x, reason: collision with root package name */
        public static final a f3421x = new a(1048576, null);

        /* renamed from: y, reason: collision with root package name */
        public static final a f3422y = new a(2097152, null, x.h.class);

        /* renamed from: z, reason: collision with root package name */
        public static final a f3423z;

        /* renamed from: a, reason: collision with root package name */
        final Object f3424a;

        /* renamed from: b, reason: collision with root package name */
        private final int f3425b;

        /* renamed from: c, reason: collision with root package name */
        private final Class f3426c;

        static {
            int i5 = Build.VERSION.SDK_INT;
            f3423z = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
            A = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, x.e.class);
            B = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
            C = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
            D = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
            E = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
            F = new a(i5 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
            G = new a(i5 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
            H = new a(i5 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
            I = new a(i5 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
            J = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
            K = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, x.f.class);
            L = new a(i5 >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, R.id.accessibilityActionMoveWindow, null, null, x.d.class);
            M = new a(i5 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
            N = new a(i5 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
            O = new a(i5 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
            P = new a(i5 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
            Q = new a(i5 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
            R = new a(i5 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
            S = new a(i5 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
            T = new a(i5 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
            U = new a(i5 >= 34 ? d.a() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
        }

        public a(int i5, CharSequence charSequence) {
            this(null, i5, charSequence, null, null);
        }

        public int a() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f3424a).getId();
        }

        public CharSequence b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f3424a).getLabel();
        }

        public boolean c(View view, Bundle bundle) {
            return false;
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            Object obj2 = this.f3424a;
            return obj2 == null ? aVar.f3424a == null : obj2.equals(aVar.f3424a);
        }

        public int hashCode() {
            Object obj = this.f3424a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("AccessibilityActionCompat: ");
            String strI = v.i(this.f3425b);
            if (strI.equals("ACTION_UNKNOWN") && b() != null) {
                strI = b().toString();
            }
            sb.append(strI);
            return sb.toString();
        }

        a(Object obj) {
            this(obj, 0, null, null, null);
        }

        private a(int i5, CharSequence charSequence, Class cls) {
            this(null, i5, charSequence, null, cls);
        }

        a(Object obj, int i5, CharSequence charSequence, x xVar, Class cls) {
            this.f3425b = i5;
            if (obj == null) {
                this.f3424a = new AccessibilityNodeInfo.AccessibilityAction(i5, charSequence);
            } else {
                this.f3424a = obj;
            }
            this.f3426c = cls;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class b {
        public static CharSequence a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getStateDescription();
        }

        public static void b(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setStateDescription(charSequence);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class c {
        public static String a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getUniqueId();
        }

        public static boolean b(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isTextSelectable();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class d {
        public static AccessibilityNodeInfo.AccessibilityAction a() {
            return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
        }

        public static void b(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.getBoundsInWindow(rect);
        }

        public static CharSequence c(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getContainerTitle();
        }

        public static boolean d(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isAccessibilityDataSensitive();
        }

        public static void e(AccessibilityNodeInfo accessibilityNodeInfo, boolean z4) {
            accessibilityNodeInfo.setAccessibilityDataSensitive(z4);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class e {
        /* JADX INFO: Access modifiers changed from: private */
        public static int b(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getChecked();
        }

        public static int c(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getExpandedState();
        }

        public static CharSequence d(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getSupplementalDescription();
        }

        public static boolean e(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isFieldRequired();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static class f {

        /* renamed from: a, reason: collision with root package name */
        final Object f3427a;

        f(Object obj) {
            this.f3427a = obj;
        }

        public static f a(int i5, int i6, boolean z4, int i7) {
            return new f(AccessibilityNodeInfo.CollectionInfo.obtain(i5, i6, z4, i7));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static class g {

        /* renamed from: a, reason: collision with root package name */
        final Object f3428a;

        g(Object obj) {
            this.f3428a = obj;
        }

        public static g a(int i5, int i6, int i7, int i8, boolean z4, boolean z5) {
            return new g(AccessibilityNodeInfo.CollectionItemInfo.obtain(i5, i6, i7, i8, z4, z5));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static class h {

        /* renamed from: a, reason: collision with root package name */
        final Object f3429a;

        h(Object obj) {
            this.f3429a = obj;
        }

        public static h a(int i5, float f5, float f6, float f7) {
            return new h(AccessibilityNodeInfo.RangeInfo.obtain(i5, f5, f6, f7));
        }
    }

    private v(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f3398a = accessibilityNodeInfo;
    }

    private SparseArray B(View view) {
        return (SparseArray) view.getTag(b2.a.I);
    }

    private boolean I() {
        return !g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    private int J(ClickableSpan clickableSpan, SparseArray sparseArray) {
        if (sparseArray != null) {
            for (int i5 = 0; i5 < sparseArray.size(); i5++) {
                if (clickableSpan.equals((ClickableSpan) ((WeakReference) sparseArray.valueAt(i5)).get())) {
                    return sparseArray.keyAt(i5);
                }
            }
        }
        int i6 = f3397d;
        f3397d = i6 + 1;
        return i6;
    }

    public static v U0(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new v(accessibilityNodeInfo);
    }

    public static v a0() {
        return U0(AccessibilityNodeInfo.obtain());
    }

    private void c0(View view) {
        SparseArray sparseArrayB = B(view);
        if (sparseArrayB != null) {
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < sparseArrayB.size(); i5++) {
                if (((WeakReference) sparseArrayB.valueAt(i5)).get() == null) {
                    arrayList.add(Integer.valueOf(i5));
                }
            }
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                sparseArrayB.remove(((Integer) arrayList.get(i6)).intValue());
            }
        }
    }

    private void d(ClickableSpan clickableSpan, Spanned spanned, int i5) {
        g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i5));
    }

    private void f() {
        this.f3398a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        this.f3398a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        this.f3398a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        this.f3398a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
    }

    private List g(String str) {
        ArrayList<Integer> integerArrayList = this.f3398a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f3398a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    private void g0(int i5, boolean z4) {
        Bundle bundleW = w();
        if (bundleW != null) {
            int i6 = bundleW.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i5);
            if (!z4) {
                i5 = 0;
            }
            bundleW.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i5 | i6);
        }
    }

    static String i(int i5) {
        if (i5 == 1) {
            return "ACTION_FOCUS";
        }
        if (i5 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i5) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.accessibilityActionScrollInDirection:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i5) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i5) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i5) {
                                    case R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R.id.accessibilityActionDragStart:
                                        return "ACTION_DRAG_START";
                                    case R.id.accessibilityActionDragDrop:
                                        return "ACTION_DRAG_DROP";
                                    case R.id.accessibilityActionDragCancel:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    private boolean j(int i5) {
        Bundle bundleW = w();
        return bundleW != null && (bundleW.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i5) == i5;
    }

    private String o() {
        int iN = n();
        return iN == 1 ? "TRUE" : iN == 2 ? "PARTIAL" : "FALSE";
    }

    public static ClickableSpan[] q(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    static String v(int i5) {
        return i5 != 0 ? i5 != 1 ? i5 != 2 ? i5 != 3 ? "UNKNOWN" : "FULL" : "PARTIAL" : "COLLAPSED" : "UNDEFINED";
    }

    private SparseArray z(View view) {
        SparseArray sparseArrayB = B(view);
        if (sparseArrayB != null) {
            return sparseArrayB;
        }
        SparseArray sparseArray = new SparseArray();
        view.setTag(b2.a.I, sparseArray);
        return sparseArray;
    }

    public CharSequence A() {
        return this.f3398a.getPackageName();
    }

    public void A0(int i5) {
        this.f3398a.setMovementGranularities(i5);
    }

    public void B0(CharSequence charSequence) {
        this.f3398a.setPackageName(charSequence);
    }

    public CharSequence C() {
        return Build.VERSION.SDK_INT >= 30 ? b.a(this.f3398a) : this.f3398a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
    }

    public void C0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f3398a.setPaneTitle(charSequence);
        } else {
            this.f3398a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    public CharSequence D() {
        return Build.VERSION.SDK_INT >= 36 ? e.d(this.f3398a) : this.f3398a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.SUPPLEMENTAL_DESCRIPTION_KEY");
    }

    public void D0(View view) {
        this.f3399b = -1;
        this.f3398a.setParent(view);
    }

    public CharSequence E() {
        if (!I()) {
            return this.f3398a.getText();
        }
        List listG = g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List listG2 = g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List listG3 = g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List listG4 = g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f3398a.getText(), 0, this.f3398a.getText().length()));
        for (int i5 = 0; i5 < listG.size(); i5++) {
            spannableString.setSpan(new l2.a(((Integer) listG4.get(i5)).intValue(), this, w().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), ((Integer) listG.get(i5)).intValue(), ((Integer) listG2.get(i5)).intValue(), ((Integer) listG3.get(i5)).intValue());
        }
        return spannableString;
    }

    public void E0(View view, int i5) {
        this.f3399b = i5;
        this.f3398a.setParent(view, i5);
    }

    public CharSequence F() {
        return Build.VERSION.SDK_INT >= 28 ? this.f3398a.getTooltipText() : this.f3398a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY");
    }

    public void F0(boolean z4) {
        this.f3398a.setPassword(z4);
    }

    public String G() {
        return Build.VERSION.SDK_INT >= 33 ? c.a(this.f3398a) : this.f3398a.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    public void G0(h hVar) {
        this.f3398a.setRangeInfo((AccessibilityNodeInfo.RangeInfo) hVar.f3429a);
    }

    public String H() {
        return this.f3398a.getViewIdResourceName();
    }

    public void H0(CharSequence charSequence) {
        this.f3398a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    public void I0(boolean z4) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f3398a.setScreenReaderFocusable(z4);
        } else {
            g0(1, z4);
        }
    }

    public void J0(boolean z4) {
        this.f3398a.setSelected(z4);
    }

    public boolean K() {
        return Build.VERSION.SDK_INT >= 34 ? d.d(this.f3398a) : j(64);
    }

    public void K0(View view, int i5) {
        this.f3400c = i5;
        this.f3398a.setSource(view, i5);
    }

    public boolean L() {
        return this.f3398a.isCheckable();
    }

    public void L0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            b.b(this.f3398a, charSequence);
        } else {
            this.f3398a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    public boolean M() {
        return this.f3398a.isClickable();
    }

    public void M0(CharSequence charSequence) {
        this.f3398a.setText(charSequence);
    }

    public boolean N() {
        return this.f3398a.isContextClickable();
    }

    public void N0(int i5, int i6) {
        this.f3398a.setTextSelection(i5, i6);
    }

    public boolean O() {
        return this.f3398a.isEnabled();
    }

    public void O0(View view) {
        this.f3398a.setTraversalAfter(view);
    }

    public boolean P() {
        return Build.VERSION.SDK_INT >= 36 ? e.e(this.f3398a) : this.f3398a.getExtras().getBoolean("androidx.view.accessibility.AccessibilityNodeInfoCompat.IS_REQUIRED_KEY");
    }

    public void P0(View view) {
        this.f3398a.setTraversalBefore(view);
    }

    public boolean Q() {
        return this.f3398a.isFocusable();
    }

    public void Q0(View view, int i5) {
        this.f3398a.setTraversalBefore(view, i5);
    }

    public boolean R() {
        return this.f3398a.isFocused();
    }

    public void R0(String str) {
        this.f3398a.setViewIdResourceName(str);
    }

    public boolean S() {
        return j(67108864);
    }

    public void S0(boolean z4) {
        this.f3398a.setVisibleToUser(z4);
    }

    public boolean T() {
        return this.f3398a.isImportantForAccessibility();
    }

    public AccessibilityNodeInfo T0() {
        return this.f3398a;
    }

    public boolean U() {
        return this.f3398a.isLongClickable();
    }

    public boolean V() {
        return this.f3398a.isPassword();
    }

    public boolean W() {
        return this.f3398a.isScrollable();
    }

    public boolean X() {
        return this.f3398a.isSelected();
    }

    public boolean Y() {
        return Build.VERSION.SDK_INT >= 33 ? c.b(this.f3398a) : j(8388608);
    }

    public boolean Z() {
        return this.f3398a.isVisibleToUser();
    }

    public void a(int i5) {
        this.f3398a.addAction(i5);
    }

    public void b(a aVar) {
        this.f3398a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f3424a);
    }

    public boolean b0(int i5, Bundle bundle) {
        return this.f3398a.performAction(i5, bundle);
    }

    public void c(View view, int i5) {
        this.f3398a.addChild(view, i5);
    }

    public void d0(boolean z4) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.e(this.f3398a, z4);
        } else {
            g0(64, z4);
        }
    }

    public void e(CharSequence charSequence, View view) {
        if (Build.VERSION.SDK_INT < 26) {
            f();
            c0(view);
            ClickableSpan[] clickableSpanArrQ = q(charSequence);
            if (clickableSpanArrQ == null || clickableSpanArrQ.length <= 0) {
                return;
            }
            w().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", b2.a.f1346a);
            SparseArray sparseArrayZ = z(view);
            for (int i5 = 0; i5 < clickableSpanArrQ.length; i5++) {
                int iJ = J(clickableSpanArrQ[i5], sparseArrayZ);
                sparseArrayZ.put(iJ, new WeakReference(clickableSpanArrQ[i5]));
                d(clickableSpanArrQ[i5], (Spanned) charSequence, iJ);
            }
        }
    }

    public void e0(boolean z4) {
        this.f3398a.setAccessibilityFocused(z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f3398a;
        if (accessibilityNodeInfo == null) {
            if (vVar.f3398a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(vVar.f3398a)) {
            return false;
        }
        return this.f3400c == vVar.f3400c && this.f3399b == vVar.f3399b;
    }

    public void f0(List list) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3398a.setAvailableExtraData(list);
        }
    }

    public List h() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f3398a.getActionList();
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i5 = 0; i5 < size; i5++) {
            arrayList.add(new a(actionList.get(i5)));
        }
        return arrayList;
    }

    public void h0(Rect rect) {
        this.f3398a.setBoundsInScreen(rect);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f3398a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public void i0(boolean z4) {
        this.f3398a.setCheckable(z4);
    }

    public void j0(boolean z4) {
        this.f3398a.setChecked(z4);
    }

    public void k(Rect rect) {
        this.f3398a.getBoundsInParent(rect);
    }

    public void k0(CharSequence charSequence) {
        this.f3398a.setClassName(charSequence);
    }

    public void l(Rect rect) {
        this.f3398a.getBoundsInScreen(rect);
    }

    public void l0(boolean z4) {
        this.f3398a.setClickable(z4);
    }

    public void m(Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.b(this.f3398a, rect);
            return;
        }
        Rect rect2 = (Rect) this.f3398a.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    public void m0(Object obj) {
        this.f3398a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((f) obj).f3427a);
    }

    public int n() {
        return Build.VERSION.SDK_INT >= 36 ? e.b(this.f3398a) : this.f3398a.getExtras().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.CHECKED_KEY", this.f3398a.isChecked() ? 1 : 0);
    }

    public void n0(Object obj) {
        this.f3398a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((g) obj).f3428a);
    }

    public void o0(CharSequence charSequence) {
        this.f3398a.setContentDescription(charSequence);
    }

    public CharSequence p() {
        return this.f3398a.getClassName();
    }

    public void p0(boolean z4) {
        this.f3398a.setContentInvalid(z4);
    }

    public void q0(int i5) {
        this.f3398a.setDrawingOrder(i5);
    }

    public CharSequence r() {
        return Build.VERSION.SDK_INT >= 34 ? d.c(this.f3398a) : this.f3398a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
    }

    public void r0(boolean z4) {
        this.f3398a.setEditable(z4);
    }

    public CharSequence s() {
        return this.f3398a.getContentDescription();
    }

    public void s0(boolean z4) {
        this.f3398a.setEnabled(z4);
    }

    public CharSequence t() {
        return this.f3398a.getError();
    }

    public void t0(CharSequence charSequence) {
        this.f3398a.setError(charSequence);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        k(rect);
        sb.append("; boundsInParent: " + rect);
        l(rect);
        sb.append("; boundsInScreen: " + rect);
        m(rect);
        sb.append("; boundsInWindow: " + rect);
        sb.append("; packageName: ");
        sb.append(A());
        sb.append("; className: ");
        sb.append(p());
        sb.append("; text: ");
        sb.append(E());
        sb.append("; error: ");
        sb.append(t());
        sb.append("; maxTextLength: ");
        sb.append(x());
        sb.append("; stateDescription: ");
        sb.append(C());
        sb.append("; contentDescription: ");
        sb.append(s());
        sb.append("; supplementalDescription: ");
        sb.append(D());
        sb.append("; tooltipText: ");
        sb.append(F());
        sb.append("; viewIdResName: ");
        sb.append(H());
        sb.append("; uniqueId: ");
        sb.append(G());
        sb.append("; checkable: ");
        sb.append(L());
        sb.append("; checked: ");
        sb.append(o());
        sb.append("; fieldRequired: ");
        sb.append(P());
        sb.append("; focusable: ");
        sb.append(Q());
        sb.append("; focused: ");
        sb.append(R());
        sb.append("; selected: ");
        sb.append(X());
        sb.append("; clickable: ");
        sb.append(M());
        sb.append("; longClickable: ");
        sb.append(U());
        sb.append("; contextClickable: ");
        sb.append(N());
        sb.append("; expandedState: ");
        sb.append(v(u()));
        sb.append("; enabled: ");
        sb.append(O());
        sb.append("; password: ");
        sb.append(V());
        sb.append("; scrollable: " + W());
        sb.append("; containerTitle: ");
        sb.append(r());
        sb.append("; granularScrollingSupported: ");
        sb.append(S());
        sb.append("; importantForAccessibility: ");
        sb.append(T());
        sb.append("; visible: ");
        sb.append(Z());
        sb.append("; isTextSelectable: ");
        sb.append(Y());
        sb.append("; accessibilityDataSensitive: ");
        sb.append(K());
        sb.append("; [");
        List listH = h();
        for (int i5 = 0; i5 < listH.size(); i5++) {
            a aVar = (a) listH.get(i5);
            String strI = i(aVar.a());
            if (strI.equals("ACTION_UNKNOWN") && aVar.b() != null) {
                strI = aVar.b().toString();
            }
            sb.append(strI);
            if (i5 != listH.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public int u() {
        return Build.VERSION.SDK_INT >= 36 ? e.c(this.f3398a) : this.f3398a.getExtras().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.EXPANDED_STATE_KEY", 0);
    }

    public void u0(boolean z4) {
        this.f3398a.setFocusable(z4);
    }

    public void v0(boolean z4) {
        this.f3398a.setFocused(z4);
    }

    public Bundle w() {
        return this.f3398a.getExtras();
    }

    public void w0(boolean z4) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f3398a.setHeading(z4);
        } else {
            g0(2, z4);
        }
    }

    public int x() {
        return this.f3398a.getMaxTextLength();
    }

    public void x0(boolean z4) {
        this.f3398a.setImportantForAccessibility(z4);
    }

    public int y() {
        return this.f3398a.getMovementGranularities();
    }

    public void y0(boolean z4) {
        this.f3398a.setLongClickable(z4);
    }

    public void z0(int i5) {
        this.f3398a.setMaxTextLength(i5);
    }
}
