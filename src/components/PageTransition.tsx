import { forwardRef, type ReactNode } from 'react';
import { motion, type Variants } from 'framer-motion';
import { useDeviceStore } from '../store/useDeviceStore';

const viewVariants: Variants = {
  enter: (direction: number) => ({
    opacity: 0,
    x: direction > 0 ? 44 : -32,
    scale: direction > 0 ? 0.988 : 0.978,
  }),
  center: {
    opacity: 1,
    x: 0,
    scale: 1,
    pointerEvents: 'auto',
    transition: {
      type: 'spring',
      stiffness: 460,
      damping: 36,
      mass: 0.85,
    },
  },
  exit: (direction: number) => ({
    opacity: 0,
    x: direction > 0 ? -28 : 44,
    scale: direction > 0 ? 0.978 : 0.988,
    pointerEvents: 'none',
    transition: {
      duration: 0.15,
      ease: [0.32, 0, 0.67, 0],
    },
  }),
};

interface PageTransitionProps {
  className: string;
  children: ReactNode;
}

export const PageTransition = forwardRef<HTMLDivElement, PageTransitionProps>(
  ({ className, children }, ref) => {
    const navDirection = useDeviceStore((s) => s.navDirection);

    return (
      <motion.div
        ref={ref}
        className={`page-view-frame ${className}`}
        custom={navDirection}
        variants={viewVariants}
        initial="enter"
        animate="center"
        exit="exit"
      >
        {children}
      </motion.div>
    );
  }
);

PageTransition.displayName = 'PageTransition';
