package j2;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.FrameLayout;
import b1.d1;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f1825a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final g f1826b;

    /* renamed from: c, reason: collision with root package name */
    public c2.b f1827c;

    /* renamed from: d, reason: collision with root package name */
    public c2.b f1828d;

    /* renamed from: e, reason: collision with root package name */
    public int f1829e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1830f;

    public c(g gVar, ArrayList arrayList) {
        c2.b bVar = c2.b.f972e;
        this.f1827c = bVar;
        this.f1828d = bVar;
        a(arrayList, false);
        a(arrayList, true);
        ArrayList arrayList2 = gVar.f1839b;
        if (!arrayList2.contains(this)) {
            arrayList2.add(this);
            c2.b bVar2 = gVar.f1840c;
            c2.b bVar3 = gVar.f1841d;
            this.f1827c = bVar2;
            this.f1828d = bVar3;
            c();
            b(gVar.f1842e);
        }
        this.f1826b = gVar;
    }

    public final void a(List list, boolean z4) {
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            a aVar = (a) list.get(i4);
            aVar.getClass();
            if (true == z4) {
                c cVar = aVar.f1812e;
                if (cVar != null) {
                    throw new IllegalStateException(aVar + " is already controlled by " + cVar);
                }
                aVar.f1812e = this;
                this.f1825a.add(aVar);
            }
        }
    }

    public final void b(int i4) {
        ArrayList arrayList = this.f1825a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a aVar = (a) arrayList.get(size);
            if (!aVar.f1814g) {
                ColorDrawable colorDrawable = aVar.f1813f;
                if (aVar.f1815h != i4) {
                    aVar.f1815h = i4;
                    colorDrawable.setColor(i4);
                    b bVar = aVar.f1809b;
                    bVar.f1820e = colorDrawable;
                    d1 d1Var = bVar.f1824i;
                    if (d1Var != null) {
                        ((View) d1Var.f335f).setBackground(colorDrawable);
                    }
                }
            }
        }
    }

    public final void c() {
        int i4;
        c2.b bVarC;
        ArrayList arrayList = this.f1825a;
        c2.b bVar = c2.b.f972e;
        c2.b bVarA = bVar;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a aVar = (a) arrayList.get(size);
            c2.b bVar2 = this.f1827c;
            c2.b bVar3 = this.f1828d;
            aVar.f1810c = bVar2;
            b bVar4 = aVar.f1809b;
            aVar.f1811d = bVar3;
            if (!bVar4.f1818c.equals(bVarA)) {
                bVar4.f1818c = bVarA;
                d1 d1Var = bVar4.f1824i;
                if (d1Var != null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d1Var.f334e;
                    layoutParams.leftMargin = bVarA.f973a;
                    layoutParams.topMargin = bVarA.f974b;
                    layoutParams.rightMargin = bVarA.f975c;
                    layoutParams.bottomMargin = bVarA.f976d;
                    ((View) d1Var.f335f).setLayoutParams(layoutParams);
                }
            }
            int i5 = aVar.f1808a;
            if (i5 == 1) {
                i4 = aVar.f1810c.f973a;
                int i6 = aVar.f1811d.f973a;
                if (bVar4.f1816a != i6) {
                    bVar4.f1816a = i6;
                    d1 d1Var2 = bVar4.f1824i;
                    if (d1Var2 != null) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) d1Var2.f334e;
                        layoutParams2.width = i6;
                        ((View) d1Var2.f335f).setLayoutParams(layoutParams2);
                    }
                }
                bVarC = c2.b.c(i4, 0, 0, 0);
            } else if (i5 == 2) {
                i4 = aVar.f1810c.f974b;
                int i7 = aVar.f1811d.f974b;
                if (bVar4.f1817b != i7) {
                    bVar4.f1817b = i7;
                    d1 d1Var3 = bVar4.f1824i;
                    if (d1Var3 != null) {
                        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) d1Var3.f334e;
                        layoutParams3.height = i7;
                        ((View) d1Var3.f335f).setLayoutParams(layoutParams3);
                    }
                }
                bVarC = c2.b.c(0, i4, 0, 0);
            } else if (i5 == 4) {
                i4 = aVar.f1810c.f975c;
                int i8 = aVar.f1811d.f975c;
                if (bVar4.f1816a != i8) {
                    bVar4.f1816a = i8;
                    d1 d1Var4 = bVar4.f1824i;
                    if (d1Var4 != null) {
                        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) d1Var4.f334e;
                        layoutParams4.width = i8;
                        ((View) d1Var4.f335f).setLayoutParams(layoutParams4);
                    }
                }
                bVarC = c2.b.c(0, 0, i4, 0);
            } else if (i5 != 8) {
                bVarC = bVar;
                i4 = 0;
            } else {
                i4 = aVar.f1810c.f976d;
                int i9 = aVar.f1811d.f976d;
                if (bVar4.f1817b != i9) {
                    bVar4.f1817b = i9;
                    d1 d1Var5 = bVar4.f1824i;
                    if (d1Var5 != null) {
                        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) d1Var5.f334e;
                        layoutParams5.height = i9;
                        ((View) d1Var5.f335f).setLayoutParams(layoutParams5);
                    }
                }
                bVarC = c2.b.c(0, 0, 0, i4);
            }
            boolean z4 = i4 > 0;
            if (bVar4.f1819d != z4) {
                bVar4.f1819d = z4;
                d1 d1Var6 = bVar4.f1824i;
                if (d1Var6 != null) {
                    ((View) d1Var6.f335f).setVisibility(z4 ? 0 : 4);
                }
            }
            float f4 = 0.0f;
            aVar.a(i4 > 0 ? 1.0f : 0.0f);
            if (i4 > 0) {
                f4 = 1.0f;
            }
            aVar.b(f4);
            bVarA = c2.b.a(bVarA, bVarC);
        }
    }
}
