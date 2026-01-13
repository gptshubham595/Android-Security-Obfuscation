package s1;

import android.text.Layout;
import android.text.TextPaint;
import b1.a0;
import b1.m;
import java.text.BreakIterator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import l1.g0;
import l1.p;
import l1.t;
import v.n2;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d implements p {

    /* renamed from: a, reason: collision with root package name */
    public final String f2840a;

    /* renamed from: b, reason: collision with root package name */
    public final g0 f2841b;

    /* renamed from: c, reason: collision with root package name */
    public final List f2842c;

    /* renamed from: d, reason: collision with root package name */
    public final List f2843d;

    /* renamed from: e, reason: collision with root package name */
    public final o1.e f2844e;

    /* renamed from: f, reason: collision with root package name */
    public final w1.c f2845f;

    /* renamed from: g, reason: collision with root package name */
    public final e f2846g;

    /* renamed from: h, reason: collision with root package name */
    public final CharSequence f2847h;

    /* renamed from: i, reason: collision with root package name */
    public final m1.e f2848i;

    /* renamed from: j, reason: collision with root package name */
    public m f2849j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f2850k;

    /* renamed from: l, reason: collision with root package name */
    public final int f2851l;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x07d8  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x0924  */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, s1.d] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v30, types: [java.lang.CharSequence, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public d(java.lang.String r39, l1.g0 r40, java.util.List r41, java.util.List r42, o1.e r43, w1.c r44) {
        /*
            Method dump skipped, instructions count: 2555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s1.d.<init>(java.lang.String, l1.g0, java.util.List, java.util.List, o1.e, w1.c):void");
    }

    @Override // l1.p
    public final boolean a() {
        m mVar = this.f2849j;
        if (mVar != null ? mVar.t() : false) {
            return true;
        }
        if (!this.f2850k) {
            t tVar = this.f2841b.f1979c;
            a1.d dVar = i.f2864a;
            a1.d dVar2 = i.f2864a;
            n2 n2VarH = (n2) dVar2.f37e;
            if (n2VarH == null) {
                if (m2.j.f2196k != null) {
                    n2VarH = dVar2.h();
                    dVar2.f37e = n2VarH;
                } else {
                    n2VarH = j.f2865a;
                }
            }
            if (((Boolean) n2VarH.getValue()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // l1.p
    public final float b() {
        return this.f2848i.c();
    }

    public final float c() {
        float f4;
        m1.e eVar = this.f2848i;
        float f5 = eVar.f2161e;
        TextPaint textPaint = eVar.f2158b;
        if (!Float.isNaN(f5)) {
            return eVar.f2161e;
        }
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        CharSequence charSequence = eVar.f2157a;
        lineInstance.setText(new m1.b(charSequence, charSequence.length()));
        PriorityQueue priorityQueue = new PriorityQueue(10, new a0(4));
        int i4 = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new d3.h(Integer.valueOf(i4), Integer.valueOf(next)));
            } else {
                d3.h hVar = (d3.h) priorityQueue.peek();
                if (hVar != null && ((Number) hVar.f1053e).intValue() - ((Number) hVar.f1052d).intValue() < next - i4) {
                    priorityQueue.poll();
                    priorityQueue.add(new d3.h(Integer.valueOf(i4), Integer.valueOf(next)));
                }
            }
            i4 = next;
        }
        if (priorityQueue.isEmpty()) {
            f4 = 0.0f;
        } else {
            Iterator it = priorityQueue.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            d3.h hVar2 = (d3.h) it.next();
            float desiredWidth = Layout.getDesiredWidth(eVar.b(), ((Number) hVar2.f1052d).intValue(), ((Number) hVar2.f1053e).intValue(), textPaint);
            while (it.hasNext()) {
                d3.h hVar3 = (d3.h) it.next();
                desiredWidth = Math.max(desiredWidth, Layout.getDesiredWidth(eVar.b(), ((Number) hVar3.f1052d).intValue(), ((Number) hVar3.f1053e).intValue(), textPaint));
            }
            f4 = desiredWidth;
        }
        eVar.f2161e = f4;
        return f4;
    }
}
