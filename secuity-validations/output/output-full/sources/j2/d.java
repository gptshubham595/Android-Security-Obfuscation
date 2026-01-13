package j2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.z;
import com.example.sample.R;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d extends FrameLayout {

    /* renamed from: f, reason: collision with root package name */
    public static final Object f1831f = new Object();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f1832d;

    /* renamed from: e, reason: collision with root package name */
    public c f1833e;

    public d(Context context, List list) {
        super(context);
        this.f1832d = new ArrayList();
        setProtections(list);
    }

    private g getOrInstallSystemBarStateMonitor() {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(R.id.tag_system_bar_state_monitor);
        if (tag instanceof g) {
            return (g) tag;
        }
        g gVar = new g(viewGroup);
        viewGroup.setTag(R.id.tag_system_bar_state_monitor, gVar);
        return gVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b7 A[LOOP:0: B:6:0x0023->B:26:0x00b7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            r13 = this;
            java.util.ArrayList r0 = r13.f1832d
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto La
            goto Lc8
        La:
            j2.g r1 = r13.getOrInstallSystemBarStateMonitor()
            j2.c r2 = new j2.c
            r2.<init>(r1, r0)
            r13.f1833e = r2
            int r0 = r13.getChildCount()
            j2.c r1 = r13.f1833e
            java.util.ArrayList r1 = r1.f1825a
            int r1 = r1.size()
            r2 = 0
            r3 = r2
        L23:
            if (r3 >= r1) goto Lc8
            j2.c r4 = r13.f1833e
            java.util.ArrayList r4 = r4.f1825a
            java.lang.Object r4 = r4.get(r3)
            j2.a r4 = (j2.a) r4
            android.content.Context r5 = r13.getContext()
            int r6 = r3 + r0
            j2.b r7 = r4.f1809b
            int r4 = r4.f1808a
            r8 = 1
            r9 = 4
            r10 = -1
            if (r4 == r8) goto L6c
            r8 = 2
            if (r4 == r8) goto L67
            if (r4 == r9) goto L60
            r8 = 8
            if (r4 != r8) goto L4c
            int r4 = r7.f1817b
            r8 = 80
            goto L70
        L4c:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unexpected side: "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L60:
            int r4 = r7.f1816a
            r8 = 5
        L63:
            r12 = r10
            r10 = r4
            r4 = r12
            goto L70
        L67:
            int r4 = r7.f1817b
            r8 = 48
            goto L70
        L6c:
            int r4 = r7.f1816a
            r8 = 3
            goto L63
        L70:
            android.widget.FrameLayout$LayoutParams r11 = new android.widget.FrameLayout$LayoutParams
            r11.<init>(r10, r4, r8)
            c2.b r4 = r7.f1818c
            int r8 = r4.f973a
            r11.leftMargin = r8
            int r8 = r4.f974b
            r11.topMargin = r8
            int r8 = r4.f975c
            r11.rightMargin = r8
            int r4 = r4.f976d
            r11.bottomMargin = r4
            android.view.View r4 = new android.view.View
            r4.<init>(r5)
            java.lang.Object r5 = j2.d.f1831f
            r4.setTag(r5)
            float r5 = r7.f1821f
            r4.setTranslationX(r5)
            float r5 = r7.f1822g
            r4.setTranslationY(r5)
            float r5 = r7.f1823h
            r4.setAlpha(r5)
            boolean r5 = r7.f1819d
            if (r5 == 0) goto La5
            r9 = r2
        La5:
            r4.setVisibility(r9)
            android.graphics.drawable.ColorDrawable r5 = r7.f1820e
            r4.setBackground(r5)
            b1.d1 r5 = new b1.d1
            r8 = 7
            r5.<init>(r8, r11, r4)
            b1.d1 r8 = r7.f1824i
            if (r8 != 0) goto Lc0
            r7.f1824i = r5
            r13.addView(r4, r6, r11)
            int r3 = r3 + 1
            goto L23
        Lc0:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Trying to overwrite the existing callback. Did you send one protection to multiple ProtectionLayouts?"
            r0.<init>(r1)
            throw r0
        Lc8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j2.d.a():void");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4, ViewGroup.LayoutParams layoutParams) {
        if (view != null && view.getTag() != f1831f) {
            c cVar = this.f1833e;
            int childCount = getChildCount() - (cVar != null ? cVar.f1825a.size() : 0);
            if (i4 > childCount || i4 < 0) {
                i4 = childCount;
            }
        }
        super.addView(view, i4, layoutParams);
    }

    public final void b() {
        if (this.f1833e != null) {
            removeViews(getChildCount() - this.f1833e.f1825a.size(), this.f1833e.f1825a.size());
            int size = this.f1833e.f1825a.size();
            for (int i4 = 0; i4 < size; i4++) {
                ((a) this.f1833e.f1825a.get(i4)).f1809b.f1824i = null;
            }
            c cVar = this.f1833e;
            ArrayList arrayList = cVar.f1825a;
            if (!cVar.f1830f) {
                cVar.f1830f = true;
                cVar.f1826b.f1839b.remove(cVar);
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    ((a) arrayList.get(size2)).f1812e = null;
                }
                arrayList.clear();
            }
            this.f1833e = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f1833e != null) {
            b();
        }
        a();
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(R.id.tag_system_bar_state_monitor);
        if (tag instanceof g) {
            g gVar = (g) tag;
            if (gVar.f1839b.isEmpty()) {
                gVar.f1838a.post(new z(7, gVar));
                viewGroup.setTag(R.id.tag_system_bar_state_monitor, null);
            }
        }
    }

    public void setProtections(List<a> list) {
        ArrayList arrayList = this.f1832d;
        arrayList.clear();
        arrayList.addAll(list);
        if (isAttachedToWindow()) {
            b();
            a();
            requestApplyInsets();
        }
    }
}
