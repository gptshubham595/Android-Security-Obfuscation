package x0;

import android.os.Build;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private long f5899a;

    /* renamed from: b, reason: collision with root package name */
    private final SparseLongArray f5900b = new SparseLongArray();

    /* renamed from: c, reason: collision with root package name */
    private final SparseBooleanArray f5901c = new SparseBooleanArray();

    /* renamed from: d, reason: collision with root package name */
    private final List f5902d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private int f5903e = -1;

    /* renamed from: f, reason: collision with root package name */
    private int f5904f = -1;

    private final void a(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0 && actionMasked != 5) {
            if (actionMasked != 9) {
                return;
            }
            int pointerId = motionEvent.getPointerId(0);
            if (this.f5900b.indexOfKey(pointerId) < 0) {
                SparseLongArray sparseLongArray = this.f5900b;
                long j5 = this.f5899a;
                this.f5899a = 1 + j5;
                sparseLongArray.put(pointerId, j5);
                return;
            }
            return;
        }
        int actionIndex = motionEvent.getActionIndex();
        int pointerId2 = motionEvent.getPointerId(actionIndex);
        if (this.f5900b.indexOfKey(pointerId2) < 0) {
            SparseLongArray sparseLongArray2 = this.f5900b;
            long j6 = this.f5899a;
            this.f5899a = 1 + j6;
            sparseLongArray2.put(pointerId2, j6);
            if (motionEvent.getToolType(actionIndex) == 3) {
                this.f5901c.put(pointerId2, true);
            }
        }
    }

    private final void b(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 1) {
            return;
        }
        int toolType = motionEvent.getToolType(0);
        int source = motionEvent.getSource();
        if (toolType == this.f5903e && source == this.f5904f) {
            return;
        }
        this.f5903e = toolType;
        this.f5904f = source;
        this.f5901c.clear();
        this.f5900b.clear();
    }

    private final z d(g0 g0Var, MotionEvent motionEvent, int i5, boolean z4) {
        long jC;
        long jA;
        int i6;
        long jF = f(motionEvent.getPointerId(i5));
        float pressure = motionEvent.getPressure(i5);
        char c5 = ' ';
        long j5 = 4294967295L;
        long jE = o0.f.e((Float.floatToRawIntBits(motionEvent.getY(i5)) & 4294967295L) | (Float.floatToRawIntBits(motionEvent.getX(i5)) << 32));
        long jG = o0.f.g(jE, 0.0f, 0.0f, 3, null);
        if (i5 == 0) {
            jA = o0.f.e((Float.floatToRawIntBits(motionEvent.getRawY()) & 4294967295L) | (Float.floatToRawIntBits(motionEvent.getRawX()) << 32));
            jC = g0Var.C(jA);
        } else if (Build.VERSION.SDK_INT >= 29) {
            jA = i.f5911a.a(motionEvent, i5);
            jC = g0Var.C(jA);
        } else {
            long jD = g0Var.d(jE);
            jC = jE;
            jA = jD;
        }
        int toolType = motionEvent.getToolType(i5);
        int iE = toolType != 0 ? toolType != 1 ? toolType != 2 ? toolType != 3 ? toolType != 4 ? f0.f5905a.e() : f0.f5905a.a() : f0.f5905a.b() : f0.f5905a.c() : f0.f5905a.d() : f0.f5905a.e();
        ArrayList arrayList = new ArrayList(motionEvent.getHistorySize());
        int historySize = motionEvent.getHistorySize();
        int i7 = 0;
        while (i7 < historySize) {
            float historicalX = motionEvent.getHistoricalX(i5, i7);
            float historicalY = motionEvent.getHistoricalY(i5, i7);
            char c6 = c5;
            long j6 = j5;
            if ((Float.floatToRawIntBits(historicalX) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(historicalY) & Integer.MAX_VALUE) >= 2139095040) {
                i6 = i7;
            } else {
                long jE2 = o0.f.e((Float.floatToRawIntBits(historicalX) << c6) | (Float.floatToRawIntBits(historicalY) & j6));
                i6 = i7;
                arrayList.add(new b(motionEvent.getHistoricalEventTime(i6), jE2, jE2, null));
            }
            i7 = i6 + 1;
            c5 = c6;
            j5 = j6;
        }
        return new z(jF, motionEvent.getEventTime(), jA, jC, z4, pressure, iE, this.f5901c.get(motionEvent.getPointerId(i5), false), arrayList, motionEvent.getActionMasked() == 8 ? o0.f.e((Float.floatToRawIntBits((-motionEvent.getAxisValue(9)) + 0.0f) & j5) | (Float.floatToRawIntBits(motionEvent.getAxisValue(10)) << c5)) : o0.f.f3816b.c(), jG, null);
    }

    private final long f(int i5) {
        long jValueAt;
        int iIndexOfKey = this.f5900b.indexOfKey(i5);
        if (iIndexOfKey >= 0) {
            jValueAt = this.f5900b.valueAt(iIndexOfKey);
        } else {
            jValueAt = this.f5899a;
            this.f5899a = 1 + jValueAt;
            this.f5900b.put(i5, jValueAt);
        }
        return v.a(jValueAt);
    }

    private final boolean g(MotionEvent motionEvent, int i5) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i6 = 0; i6 < pointerCount; i6++) {
            if (motionEvent.getPointerId(i6) == i5) {
                return true;
            }
        }
        return false;
    }

    private final void h(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 6) {
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            if (!this.f5901c.get(pointerId, false)) {
                this.f5900b.delete(pointerId);
                this.f5901c.delete(pointerId);
            }
        }
        if (this.f5900b.size() > motionEvent.getPointerCount()) {
            for (int size = this.f5900b.size() - 1; -1 < size; size--) {
                int iKeyAt = this.f5900b.keyAt(size);
                if (!g(motionEvent, iKeyAt)) {
                    this.f5900b.removeAt(size);
                    this.f5901c.delete(iKeyAt);
                }
            }
        }
    }

    public final y c(MotionEvent motionEvent, g0 g0Var) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 3 || actionMasked == 4) {
            this.f5900b.clear();
            this.f5901c.clear();
            return null;
        }
        b(motionEvent);
        a(motionEvent);
        boolean z4 = actionMasked == 9 || actionMasked == 7 || actionMasked == 10;
        boolean z5 = actionMasked == 8;
        if (z4) {
            this.f5901c.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        }
        int actionIndex = actionMasked != 1 ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
        this.f5902d.clear();
        int pointerCount = motionEvent.getPointerCount();
        int i5 = 0;
        while (i5 < pointerCount) {
            this.f5902d.add(d(g0Var, motionEvent, i5, (z4 || i5 == actionIndex || (z5 && motionEvent.getButtonState() == 0)) ? false : true));
            i5++;
        }
        h(motionEvent);
        return new y(motionEvent.getEventTime(), this.f5902d, motionEvent);
    }

    public final void e(int i5) {
        this.f5901c.delete(i5);
        this.f5900b.delete(i5);
    }
}
